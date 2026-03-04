package com.anter.anter.service.cartService.impl;

import com.anter.anter.dto.order.AddItemToCartRequestDto;
import com.anter.anter.dto.order.CartDto;
import com.anter.anter.dto.order.CartItemDto;
import com.anter.anter.dto.order.CartValidationResult;
import com.anter.anter.dto.products.productEventDto.ProductLifeCycleEventDto;
import com.anter.anter.dto.user.messageModel.MessageToAll;
import com.anter.anter.jpaRepo.*;
import com.anter.anter.mapper.CartItemMapper;
import com.anter.anter.model.order.Cart;
import com.anter.anter.model.order.CartItem;
import com.anter.anter.model.order.ShipmentAntar;
import com.anter.anter.model.products.*;
import com.anter.anter.model.users.User;
import com.anter.anter.service.cartService.CartService;
import com.anter.anter.service.kafkaService.producers.LifeCycleProducer;
import jakarta.persistence.EntityManager;
import jakarta.persistence.LockModeType;
import jakarta.persistence.PersistenceContext;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
@ConditionalOnProperty(
        value = "spring.kafka.enabled",
        havingValue = "false",
        matchIfMissing = false
)
@Service
@Slf4j
public class CartServiceImpl implements CartService {
    @Autowired
    private CartRepo cartRepo;
    @Autowired
    private CartItemRepo cartItemRepo;
    @Autowired
    private UserRepo userRepo;
    @Autowired
    private ProductsRepo productsRepo;
    @Autowired
    private ProductBatchRepo productBatchRepo;
    @Autowired
    private ProductLifecycleEventRepo lifecycleEventRepo;
    @Autowired
    private CartItemMapper cartItemMapper;
    @Autowired
    private LifeCycleProducer lifeCycleProducer;
    @PersistenceContext
    private EntityManager entityManager;
    @Autowired
    private ShipmentAntarRepo shipmentAntarRepo;

    @Transactional(rollbackFor = Exception.class)
    @Override
    public MessageToAll addCart(String email, AddItemToCartRequestDto addItem) {
        User user = userRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found with email: " + email));

        Cart cart = cartRepo.findByUser(user)
                .orElseGet(() -> {
                    Cart newCart = new Cart();
                    newCart.setUser(user);
                    return cartRepo.save(newCart);
                });

        Products product = productsRepo.findById(addItem.getProductId())
                .orElseThrow(() -> new RuntimeException("Product not found with ID: " + addItem.getProductId()));

        int requestedQty = Optional.ofNullable(addItem.getQuantity())
                .filter(q -> q > 0)
                .orElse(product.getInitialQuantity());

        if (requestedQty <= 0) throw new IllegalArgumentException("Quantity must be > 0");

        List<ProductBatch> batches = productBatchRepo.findAvailableProductBatchesForAddToCart(product, LocalDate.now());

        int remaining = requestedQty;
        int added = 0;
        List<ProductLifeCycleEventDto> eventsToSend = new ArrayList<>();

        // allocate from batches if present
        if (!batches.isEmpty()) {
            for (ProductBatch pb : batches) {
                if (remaining <= 0) break;

                ProductBatch locked = entityManager.find(ProductBatch.class, pb.getId(), LockModeType.PESSIMISTIC_WRITE);
                if (locked == null || locked.getQuantity() <= 0) continue;

                int take = Math.min(locked.getQuantity(), remaining);

                CartItem cartItem = cartItemRepo.findByCartAndProductBatch(cart, locked)
                        .orElseGet(() -> {
                            CartItem ci = new CartItem();
                            ci.setCart(cart);
                            ci.setProductBatch(locked);
                            ci.setProduct(locked.getProduct());
                            ci.setQuantity(0);
                            ci.setPricePerUnit(locked.getProduct().getUnitPrice());
                            return ci;
                        });

                cartItem.setQuantity(cartItem.getQuantity() + take);
                cartItemRepo.save(cartItem);

                ProductLifeCycleEventDto ev = new ProductLifeCycleEventDto();
                ev.setProductBatchId(locked.getId());
                ev.setProductId(locked.getProduct().getId());
                ev.setQuantity(take); // important: only the delta reserved now
                ev.setEventType(ProductLifecycleEventType.ADDED_TO_CART);
                ev.setPerformedBy(user.getEmail());
                ev.setEventTimestamp(LocalDateTime.now());
                eventsToSend.add(ev);

                remaining -= take;
                added += take;
            }
        }

        // if still remaining or no batches at all, create/append CartItem without batch
        if (remaining > 0) {
            CartItem noBatch = cartItemRepo.findByCartAndProductAndProductBatchIsNull(cart, product)
                    .orElseGet(() -> {
                        CartItem ci = new CartItem();
                        ci.setCart(cart);
                        ci.setProduct(product);
                        ci.setQuantity(0);
                        ci.setPricePerUnit(product.getUnitPrice());
                        return ci;
                    });

            noBatch.setQuantity(noBatch.getQuantity() + remaining);
            cartItemRepo.save(noBatch);

            ProductLifeCycleEventDto ev = new ProductLifeCycleEventDto();
            ev.setProductBatchId(null);
            ev.setProductId(product.getId());
            ev.setQuantity(remaining);
            ev.setEventType(ProductLifecycleEventType.ADDED_TO_CART);
            ev.setPerformedBy(user.getEmail());
            ev.setEventTimestamp(LocalDateTime.now());
            eventsToSend.add(ev);

            added += remaining;
            remaining = 0;
        }

        // send lifecycle events (ideally via outbox; here we send in-transaction)
        eventsToSend.forEach(lifeCycleProducer::send);

        String msg = (added == requestedQty)
                ? "Added " + added + " units to cart for product " + product.getItemName()
                : "Added " + added + " units to cart. Remaining will be handled as backorder at checkout.";
        return new MessageToAll<>(msg);
    }


// Updated to handle no-batch items correctly and improve logging
    @Transactional(readOnly = true)
    @Override

    public CartValidationResult validateAndPrepareCartForOrder(Cart cart) {
        if (cart == null || cart.getId() == null) {
            throw new IllegalArgumentException("Cart invalid");
        }

        List<CartItem> cartItems = cartItemRepo.findByCartWithProductAndBatchAndManufacturers(cart);

        if (cartItems.isEmpty()) {
            throw new RuntimeException("Cart is empty. Cannot proceed with order.");
        }

        BigDecimal subtotal = BigDecimal.ZERO;
        List<CartItem> availableItems = new ArrayList<>();
        List<CartItem> unavailableItems = new ArrayList<>();
        List<String> messages = new ArrayList<>();
        List<CartItem> noBatchItems = new ArrayList<>();

        for (CartItem ci : cartItems) {
            if (ci.getProductBatch() == null) {
                if (ci.getProduct() == null) {
                    messages.add("CartItem " + ci.getId() + " has no product and no batch");
                    unavailableItems.add(ci);
                    continue;
                }
                subtotal = subtotal.add(ci.getProduct().getUnitPrice().multiply(BigDecimal.valueOf(ci.getQuantity())));
                noBatchItems.add(ci);
                continue;
            }

            ProductBatch pb = ci.getProductBatch();
            Products p = pb.getProduct();

            if (p == null) {
                messages.add("CartItem " + ci.getId() + " missing product for batch " + pb.getId());
                unavailableItems.add(ci);
                continue;
            }


            boolean isExpired = pb.getExpiryDate() != null && pb.getExpiryDate().isBefore(LocalDate.now());
            ProductLifecycleEventType latest = lifecycleEventRepo.findLatestEventByProductBatchNative(pb.getId())
                    .map(ProductLifecycleEvent::getEventType).orElse(null);


            if (!isExpired && (latest == null ||
                    latest == ProductLifecycleEventType.ADDED_TO_CART ||
                    latest == ProductLifecycleEventType.PICKED_FOR_ORDER)) {
                int availableQty = Math.min(ci.getQuantity(), pb.getQuantity());
                int backorderQty = ci.getQuantity() - availableQty;

                if (availableQty > 0) {
                    CartItem availableCi = ci;
                    availableCi.setQuantity(availableQty);
                    availableItems.add(availableCi);
                    subtotal = subtotal.add(p.getUnitPrice().multiply(BigDecimal.valueOf(availableQty)));
                }

                if (backorderQty > 0) {
                    CartItem backorderCi =cloneCartItem(ci);
                    backorderCi.setQuantity(backorderQty);
                    noBatchItems.add(backorderCi);
                    subtotal = subtotal.add(p.getUnitPrice().multiply(BigDecimal.valueOf(backorderQty)));
                }
            } else {
                String reason = isExpired ? "is Expired" : "has status " + (latest != null ? latest : "unknown");
                messages.add(p.getItemName() + " (Serial: " + pb.getSerialNumber() + ") " + reason);
                unavailableItems.add(ci);
            }
        }

        return new CartValidationResult(subtotal, availableItems, unavailableItems, messages, noBatchItems);
    }
    private CartItem cloneCartItem(CartItem original) {
        CartItem clone = new CartItem();
        clone.setCart(original.getCart());
        clone.setProduct(original.getProduct());
        clone.setProductBatch(original.getProductBatch());
        return clone;
    }
    @Transactional
    @Override
    public MessageToAll removeItemFromCart(String userEmail, Long cartItemId, int quantityToRemove) {
        User user = userRepo.findByEmail(userEmail)
                .orElseThrow(() -> new RuntimeException("User not found with email: " + userEmail));

        Cart cart = cartRepo.findByUser(user)
                .orElseThrow(() -> new RuntimeException("Cart not found for user: " + userEmail));

        CartItem cartItem = cartItemRepo.findById(cartItemId)
                .orElseThrow(() -> new RuntimeException("Cart item not found with ID: " + cartItemId));

        if (!cartItem.getCart().getId().equals(cart.getId())) {
            throw new RuntimeException("Cart item " + cartItemId + " does not belong to user's cart.");
        }
        ProductBatch productBatch = cartItem.getProductBatch();


        if (quantityToRemove >= cartItem.getQuantity()) {
        cartItemRepo.delete(cartItem);
        }else{
            cartItem.setQuantity(cartItem.getQuantity() - quantityToRemove);
            cartItemRepo.save(cartItem);
        }

        if (productBatch != null) {
            ProductLifecycleEvent removedFromCartEvent = new ProductLifecycleEvent();
            removedFromCartEvent.setProductBatch(productBatch);
            removedFromCartEvent.setProduct(cartItem.getProduct());
            removedFromCartEvent.setEventType(ProductLifecycleEventType.REMOVED_FROM_CART);
            removedFromCartEvent.setPerformedBy("Removed from cart by user: " + user.getEmail() + ". CartItem ID: " + cartItem.getId());
            lifecycleEventRepo.save(removedFromCartEvent);
        }

        return new MessageToAll<>("Item removed from cart successfully.");
    }



    @Override
    public Cart getCart(User user) {
        return cartRepo.findByUser(user)
                .orElseThrow(() -> new RuntimeException("Cart not found for user: " + user.getEmail()));
    }

    @Transactional(readOnly = true)
    @Override
    public CartDto getUserCart(String userEmail) {
        User user = userRepo.findByEmail(userEmail)
                .orElseThrow(() -> new RuntimeException("User not found with email: " + userEmail));

        Cart cart = cartRepo.findByUser(user)
                .orElse(null);

        if (cart == null) {
            CartDto cartDto = new CartDto();
            cartDto.setId(null);
            cartDto.setItems(List.of());
            cartDto.setUserEmail(userEmail);
            cartDto.setTotalAmount(BigDecimal.ZERO);
            cartDto.setTotalItems(0);

            return cartDto;
        }

        List<CartItem> cartItems = cartItemRepo.findAllByCart(cart);

        List<CartItemDto> itemDtos = new ArrayList<>();
        for (CartItem item : cartItems) {

            CartItemDto dto = cartItemMapper.toDto(item, null, false);
            itemDtos.add(dto);
        }

        ShipmentAntar optionalShipmentAntar = shipmentAntarRepo.findById(1L)
                .orElseThrow(() -> new RuntimeException("Don't have delivary"));

        BigDecimal deliveryCost = optionalShipmentAntar.getBalance();

        BigDecimal totalItemsAmount = itemDtos.stream()
                .filter(itemDto -> itemDto.getPricePerUnit().compareTo(BigDecimal.ZERO) > 0)
                .map(itemDto -> itemDto.getPricePerUnit().multiply(BigDecimal.valueOf(itemDto.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        BigDecimal finalTotalAmount;
        BigDecimal shippingCostToPay;

        if (totalItemsAmount.compareTo(BigDecimal.valueOf(300)) > 0) {
            shippingCostToPay = BigDecimal.ZERO;
            finalTotalAmount = totalItemsAmount;
        } else {
            shippingCostToPay = deliveryCost;
            finalTotalAmount = totalItemsAmount.add(shippingCostToPay);
        }
        Integer totalItems = itemDtos.stream()
                .mapToInt(CartItemDto::getQuantity)
                .sum();

        return new CartDto(cart.getId(), userEmail, itemDtos, finalTotalAmount, totalItems);
    }
}