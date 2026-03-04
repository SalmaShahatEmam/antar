package com.anter.anter.service.orderService.impl;

import com.anter.anter.dto.order.*;
import com.anter.anter.dto.order.orderEvent.OrderEvent;
import com.anter.anter.dto.products.productEventDto.ProductLifeCycleEventDto;
import com.anter.anter.dto.products.productEventDto.ProductShippedEvent;
import com.anter.anter.dto.user.messageModel.MessageToAll;
import com.anter.anter.elasticService.BestSellerService;
import com.anter.anter.jpaRepo.*;
import com.anter.anter.mapper.SaleOrderMapper;
import com.anter.anter.model.addresses.AddressDetails;
import com.anter.anter.model.addresses.BillingAddress;
import com.anter.anter.model.addresses.ShippingAddress;
import com.anter.anter.model.elasicEntites.BestSellerDocument;
import com.anter.anter.model.order.*;
import com.anter.anter.model.order.enums.ApprovalStatus;
import com.anter.anter.model.order.enums.BackorderStatus;
import com.anter.anter.model.order.enums.OrderStatus;
import com.anter.anter.model.order.enums.PaymentMethod;
import com.anter.anter.model.products.ProductBatch;
import com.anter.anter.model.products.ProductLifecycleEventType;
import com.anter.anter.model.products.Products;
import com.anter.anter.model.users.Account;
import com.anter.anter.model.users.User;
import com.anter.anter.service.cartService.CartService;
import com.anter.anter.service.invoiceService.InvoiceService;
import com.anter.anter.service.kafkaService.producers.LifeCycleProducer;
import com.anter.anter.service.kafkaService.producers.OrderProducer;
import com.anter.anter.service.kafkaService.producers.ShippedProducer;
import com.anter.anter.service.notificationService.NotificationService;
import com.anter.anter.service.orderService.OrderService;

import com.anter.anter.service.paymentService.PaymentService;
import com.anter.anter.service.shipmentService.ShipmentService;
import com.anter.anter.service.userService.info.InfoService;
import com.anter.anter.service.walletService.WalletService;
import jakarta.persistence.*;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

import java.io.IOException;
import java.math.BigDecimal;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.PrivateKey;
import java.security.Signature;
import java.security.Security;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import java.util.Base64;
import java.util.stream.Collectors;

@ConditionalOnProperty(value = "spring.kafka.enabled",
        havingValue = "false")
@Slf4j
@Service
public class OrderServiceImpl implements OrderService {
    @Autowired
    private CartRepo cartRepository;
    @Autowired
    private InfoService infoService;
    @Autowired
    private InvoiceService invoiceService;
    @Autowired
    private SalesOrderRepo salesOrderRepository;
    @Autowired
    private SalesOrderItemRepo saleOrderItemRepository;
    @Autowired
    private PaymentService paymentService;
    @Autowired
    private ShipmentService shipmentService;
    @Autowired
    private NotificationService notificationService;
    @Autowired
    private AdditionalAddressesRepo addressDetailsRepository;
    @Autowired
    private ShippingAddressRepo shippingAddressRepository;
    @Autowired
    private BillingAddressRepo billingAddressRepository;
    @Autowired
    private ShippedProducer shippedProducer;
    @Autowired
    private OrderProducer kafkaProducerService;
    @Autowired
    private CartService cartService;
    @Autowired
    private CartItemRepo cartItemRepo;
    @Autowired
    private LifeCycleProducer lifeCycleProducer;
    @Autowired
    private ProductsRepo productsRepo;
    @Autowired
    private WalletService walletService;

    @Autowired
    private SaleOrderMapper salesOrderMapper;
    @Autowired
    private ProductBatchRepo productBatchRepo;

    @Autowired
    private BackorderItemRepo backorderItemRepo;
    @PersistenceContext
    private EntityManager entityManager;
    @Autowired
    private ApplicationEventPublisher eventPublisher;
    @Autowired
    private ShipmentAntarRepo shipmentAntarRepo;
    @Autowired
    private BestSellerService bestSellerService;

    private static final PrivateKey privateKey;
    static {
        try {
            Security.addProvider(new BouncyCastleProvider());
            KeyPairGenerator keyGen = KeyPairGenerator.getInstance("RSA", "BC");
            keyGen.initialize(2048);
            KeyPair pair = keyGen.generateKeyPair();
            privateKey = pair.getPrivate();
        } catch (Exception e) {
            throw new RuntimeException("Failed to initialize private key: " + e.getMessage(), e);
        }
    }

    /**
     * Returns a map: productId -> (batchId -> totalQty)
     * Also returns list of CartItems that have no batch (to be handled as backorders later).
     */
    private static class BatchAllocation {
        Map<Long, Map<Long, Integer>> byProdByBatch = new HashMap<>();
        List<CartItem> noBatchItems = new ArrayList<>();
    }

    private BatchAllocation computeBatchQtyByProductWithNoBatch(List<CartItem> items) {
        BatchAllocation res = new BatchAllocation();
        for (CartItem it : items) {
            if (it.getProductBatch() == null) {
                res.noBatchItems.add(it);
                continue;
            }
            Long productId = it.getProductBatch().getProduct().getId();
            Long productBatchId = it.getProductBatch().getId();
            res.byProdByBatch
                    .computeIfAbsent(productId, k -> new HashMap<>())
                    .merge(productBatchId, it.getQuantity(), Integer::sum);
        }
        return res;
    }




    @Override
    @Transactional(rollbackOn = Exception.class)
    public SalesOrderDto placeOrder(String userEmail, CheckoutRequestDto checkoutRequest) {
        try {
            User user = infoService.getUser(userEmail);
            Account account = infoService.getAccount(userEmail);
            Cart cart = entityManager.find(Cart.class, checkoutRequest.getCartId(), LockModeType.PESSIMISTIC_WRITE);
            if (cart == null) throw new RuntimeException("Cart not found for ID: " + checkoutRequest.getCartId());
            log.info("Locked cart ID {} for processing order", cart.getId());

            CartValidationResult validation = cartService.validateAndPrepareCartForOrder(cart);

            // Check if there are no valid items
            if (validation.getAvailableCartItemsForOrder().isEmpty() && validation.getNoBatchItems().isEmpty()) {
                throw new RuntimeException("No valid items to process for order: " + String.join("; ", validation.getUnavailableItemMessages()));
            }

            log.info("Processing order for cart ID {}: available={}, noBatchItems={}",
                    cart.getId(), validation.getAvailableCartItemsForOrder().size(), validation.getNoBatchItems().size());

            BigDecimal finalAmount = applyDiscount(validation.getSubtotalAmount(), account);
            ShipmentAntar optionalShipmentAntar = shipmentAntarRepo.findById(1L)
                    .orElseThrow(() -> new RuntimeException("Don't have delivary"));

            BigDecimal deliveryCost = optionalShipmentAntar.getBalance();

            BigDecimal shippingCostToPay;

            if (finalAmount.compareTo(BigDecimal.valueOf(300)) > 0) {
                shippingCostToPay = BigDecimal.ZERO;
                finalAmount = finalAmount;
            } else {
                shippingCostToPay = deliveryCost;
                finalAmount = finalAmount.add(shippingCostToPay);
            }
            SalesOrder order = createSalesOrder(account, checkoutRequest, finalAmount, validation.getSubtotalAmount());
            order.setRemainingAmount(finalAmount);
            order.setShipmentAmount(shippingCostToPay);
            order = salesOrderRepository.saveAndFlush(order);

            // 3) Process available items
            BigDecimal availableItemsAmount = BigDecimal.ZERO;
            List<SaleOrderItem> orderItems = new ArrayList<>();
            for (CartItem ci : validation.getAvailableCartItemsForOrder()) {
                SaleOrderItem oi = new SaleOrderItem();
                oi.setSalesOrder(order);
                oi.setProductBatch(ci.getProductBatch());
                oi.setProduct(ci.getProduct());
                oi.setQuantity(ci.getQuantity());
                oi.setUnitPrice(ci.getProductBatch().getProduct().getUnitPrice());
                oi.setTotalPrice(oi.getUnitPrice().multiply(BigDecimal.valueOf(oi.getQuantity())));
                availableItemsAmount = availableItemsAmount.add(oi.getTotalPrice());
                orderItems.add(oi);
            }
            if (!orderItems.isEmpty()) {
                saleOrderItemRepository.saveAll(orderItems);
                order.setItems(orderItems);
            }

            // 4) Process backordered items
            for (CartItem nb : validation.getNoBatchItems()) {
                BackorderItem bo = new BackorderItem();
                bo.setOrder(order);
                bo.setCart(cart);
                bo.setProduct(nb.getProduct());
                bo.setProductBatch(nb.getProductBatch()); // قد تكون partial backorder
                bo.setQuantity(nb.getQuantity());
                bo.setRemainingQuantity(nb.getQuantity());
                bo.setStatus(BackorderStatus.PENDING);
                backorderItemRepo.save(bo);
            }

            // 5) Update order amounts
            BigDecimal discountedAvailableAmount = applyDiscount(availableItemsAmount, account);
            order.setPaidAmount(discountedAvailableAmount);
            order.setRemainingAmount(finalAmount.subtract(discountedAvailableAmount));

            // 6) Handle payment and order status
            if (!orderItems.isEmpty()) {
                Payment payment = paymentService.processAndRecordPayment(order, order.getPaidAmount(), checkoutRequest);
                order.setPayment(payment);
                order.setOrderStatus(OrderStatus.PROCESSING);
            } else {
                // جميع المنتجات مؤجلة
                order.setOrderStatus(OrderStatus.PENDING);
            }

            // 7) Send events for available items
            for (CartItem ci : validation.getAvailableCartItemsForOrder()) {
                ProductLifeCycleEventDto reserveEvent = new ProductLifeCycleEventDto();
                reserveEvent.setProductId(ci.getProduct().getId());
                reserveEvent.setProductBatchId(ci.getProductBatch().getId());
                reserveEvent.setEventType(ProductLifecycleEventType.PICKED_FOR_ORDER);
                reserveEvent.setPerformedBy(userEmail);
                reserveEvent.setEventTimestamp(LocalDateTime.now());
                reserveEvent.setQuantity(ci.getQuantity());
                eventPublisher.publishEvent(reserveEvent);
            }

            order = salesOrderRepository.saveAndFlush(order);
            String signatureHash = generateDigitalSignatureForOrder(order);
            order.setOrderSignature(signatureHash);
            salesOrderRepository.saveAndFlush(order);
           notificationService.sendShipmentNotification(order);
            cleanUpCart(cart);

            publishOrderPlacedEvent(order, user);
            return salesOrderMapper.toDto(order);

        } catch (Exception e) {
            log.error("Error placing order for user {}: {}", userEmail, e.getMessage(), e);
            throw new RuntimeException("Failed to place order: " + e.getMessage(), e);
        }
    }




    private BigDecimal applyDiscount(BigDecimal subtotalAmount, Account account) {
        BigDecimal discountAmount = BigDecimal.ZERO;
        if (account.getTier() != null && account.getTier().getPercentageTier() > 0) {
            BigDecimal percentage = BigDecimal.valueOf(account.getTier().getPercentageTier()).divide(BigDecimal.valueOf(100));
            discountAmount = subtotalAmount.multiply(percentage);
        }
        BigDecimal finalAmount = subtotalAmount.subtract(discountAmount);
        return finalAmount.compareTo(BigDecimal.ZERO) < 0 ? BigDecimal.ZERO : finalAmount;
    }


    // Modified to use pessimistic locking and retry logic for cart cleanup
    @Transactional
    public void cleanUpCart( Cart cart) {
        cartItemRepo.deleteAllByCart_Id(cart.getId());
        cart.getCartItems().clear();
        cartRepository.saveAndFlush(cart);
        log.info("Cleaned up {} items from cart ID {}", cart.getId());
    }


    private String generateDigitalSignatureForOrder(SalesOrder salesOrder) {
        try {
            String dataToSign = salesOrder.getId() + salesOrder.getFinalAmount().toString() + salesOrder.getOrderStatus().toString();
            Signature signature = Signature.getInstance("SHA256withRSA", "BC");
            signature.initSign(privateKey);
            signature.update(dataToSign.getBytes());
            byte[] signedData = signature.sign();
            String signatureString = Base64.getEncoder().encodeToString(signedData);
            if (signatureString.length() > 255) {
                log.warn("Signature length {} exceeds 255 characters, truncating to 255", signatureString.length());
                signatureString = signatureString.substring(0, 255); // تقطيع إلى 255 حرفًا
            }
            return signatureString;
        } catch (Exception e) {
            log.error("Failed to generate digital signature for order ID {}: {}", salesOrder.getId(), e.getMessage());
            throw new RuntimeException("Failed to generate digital signature: " + e.getMessage(), e);
        }
    }

    @Transactional(rollbackOn = Exception.class)
    @Override
    public SalesOrder approveOrder(Long orderId, String adminEmail) throws IOException {
        SalesOrder salesOrder = salesOrderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));
        User admin = infoService.getUser(adminEmail);

        if (!"ADMIN".equals(admin.getAccount().getAccountType())) {
            throw new RuntimeException("Only admins can approve orders");
        }

        // Validate availability (lock read)
        for (SaleOrderItem item : salesOrder.getItems()) {
            if (item.getProductBatch() == null) continue; // backorder
            ProductBatch pb = entityManager.find(ProductBatch.class, item.getProductBatch().getId(), LockModeType.PESSIMISTIC_READ);
            if (pb == null || pb.getQuantity() < item.getQuantity()) {
                throw new RuntimeException("Insufficient quantity for item: " + (pb!=null && pb.getProduct()!=null ? pb.getProduct().getItemName() : "unknown"));
            }
            item.setApproved(true);
            item.setApprovedBy(admin);
        }

        salesOrder.setApprovalStatus(ApprovalStatus.APPROVED);
        salesOrder.setOrderStatus(OrderStatus.PROCESSING); // not SHIPPED yet
        salesOrderRepository.saveAndFlush(salesOrder);
        Shipment shipment = shipmentService.createAndPrepareShipment(salesOrder,
                salesOrder.getItems().stream().findFirst().get().getProductBatch(), admin.getEmail());
        salesOrder.getShipment().add(shipment);
        Invoice invoice = invoiceService.createInvoice(salesOrder.getItems(),salesOrder, admin.getAccount());
        if (invoice == null) throw new RuntimeException("Error create invoice");
        salesOrder.getInvoice().add(invoice);
        salesOrderRepository.saveAndFlush(salesOrder);
        // Send ProductShippedEvent -> consumer will handle OUT and traceability
        for (SaleOrderItem item : salesOrder.getItems()) {
            if (item.getProductBatch() == null) continue;
            BestSellerDocument bestSellerDocument = BestSellerDocument.builder()
                    .productId(item.getProduct().getId())
                    .quantity(item.getQuantity())
                    .isShow(true)
                    .build();
            bestSellerService.save(bestSellerDocument);
            ProductShippedEvent shippedEvent = new ProductShippedEvent();
            shippedEvent.setOrderId(salesOrder.getId());
            shippedEvent.setProductBatchId(item.getProductBatch().getId());
            shippedEvent.setFromDuns(admin.getAccount().getDunsNumber());
            shippedEvent.setToDuns(salesOrder.getAccount().getDunsNumber());
            shippedEvent.setQuantity(item.getQuantity());
            shippedEvent.setReceivedUnderDSCSA(validateDSCSACompliance(admin.getAccount(), item.getProductBatch())); // Dynamic check
            eventPublisher.publishEvent(shippedEvent);

        }
//        notificationService.sendOrderConfirmation(salesOrder);
        return salesOrderRepository.saveAndFlush(salesOrder);
    }
    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void handleProductReceivedEvent(ProductShippedEvent event) {
        System.out.println("🔥 Sending to Kafka after transaction commit...");
        try {
            shippedProducer.send(event);
        }catch (Exception e){
            throw  e;
        }
    }
    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void handleLifeCycleEvent(ProductLifeCycleEventDto event) {
        System.out.println("🔥 Sending to Kafka after transaction commit...");
        try {
            lifeCycleProducer.send(event);
        }catch (Exception e){
            throw  e;
        }
    }
    private boolean validateDSCSACompliance(Account admin, ProductBatch productBatch) {
        // Check supplier certificates manually

        if (admin == null) throw new RuntimeException("Supplier admin not found");

        // Validate required certificates
        if (admin.getBusinessLicence() == null || admin.getBusinessLicenceExpirationDate() == null
                || admin.getBusinessLicenceExpirationDate().isBefore(LocalDate.now())) {
            throw new RuntimeException("Invalid or expired business license for admin: " + admin.getDunsNumber()+"shehab");
        }
        if (admin.getStatePharmacyLicence() == null || admin.getStatePharmacyLicenseNumber() == null) {
            throw new RuntimeException("Missing state pharmacy license for admin: " + admin.getDunsNumber());
        }
        if (admin.getDeaCertificate() == null || admin.getDeaNumber() == null) {
            throw new RuntimeException("Missing DEA certificate for admin: " + admin.getDunsNumber());
        }
        if (admin.getResaleCertificate() == null) {
            throw new RuntimeException("Missing resale certificate for admin: " + admin.getDunsNumber());
        }

        // Additional checks (e.g., verify against a regulatory database if integrated)
        return true; // Return true only if all checks pass
    }
    private void publishOrderPlacedEvent(SalesOrder salesOrder, User user) {
        OrderEvent orderEvent = new OrderEvent(
                salesOrder.getId(),
                user.getEmail(),
                LocalDateTime.now(),
                "ORDER_PLACED",
                "Order " + salesOrder.getId() + " placed successfully by " + user.getEmail()
        );
        eventPublisher.publishEvent(orderEvent);
    }
    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void sendOrderPlacedEvent(OrderEvent event) {
        System.out.println("🔥 Sending to Kafka after transaction commit...");
        try {
            kafkaProducerService.sendOrderPlacedEvent(event);
        }catch (Exception e){
            throw  e;
        }
    }

    @Transactional
    @Override
    public SalesOrder createSalesOrderFromCart(Account account, CheckoutRequestDto checkoutRequest,
                                               BigDecimal subtotalAmount, List<CartItem> availableCartItems) {
        BigDecimal finalAmount = applyDiscount(subtotalAmount, account);
        SalesOrder salesOrder = createSalesOrder(account, checkoutRequest, finalAmount, subtotalAmount);
        List<SaleOrderItem> orderItems = new ArrayList<>();
        for (CartItem cartItem : availableCartItems) {
            SaleOrderItem orderItem = new SaleOrderItem();
            orderItem.setSalesOrder(salesOrder);
            orderItem.setProductBatch(cartItem.getProductBatch());
            orderItem.setQuantity(cartItem.getQuantity());
            orderItem.setUnitPrice(cartItem.getProductBatch().getProduct().getUnitPrice());
            orderItem.setTotalPrice(orderItem.getUnitPrice().multiply(BigDecimal.valueOf(orderItem.getQuantity())));
            orderItems.add(orderItem);
        }
        salesOrder.setItems(orderItems);
        return salesOrder;
    }



    private SalesOrder createSalesOrder(Account account, CheckoutRequestDto checkoutRequest,
                                        BigDecimal finalAmount, BigDecimal subtotalAmount) {
        SalesOrder salesOrder = new SalesOrder();
        salesOrder.setAccount(account);
        salesOrder.setOrderDate(LocalDateTime.now());
        salesOrder.setOrderStatus(OrderStatus.PENDING);
        salesOrder.setTotalAmount(subtotalAmount);
        salesOrder.setDiscountAmount(subtotalAmount.subtract(finalAmount));
        salesOrder.setRemainingAmount(subtotalAmount);
        salesOrder.setFinalAmount(finalAmount);
        salesOrder.setIsPaid(false);
        salesOrder.setPaymentMethod(checkoutRequest.getPaymentMethod());

        AddressDetails addressDetails = addressDetailsRepository.findByNameAndAccount_AccountId(checkoutRequest.getAddressName(), account.getAccountId())
                .orElse(null);
        BillingAddress billingAddress = billingAddressRepository.findByNameAndAccount_AccountId(checkoutRequest.getAddressName(), account.getAccountId())
                .orElse(null);
        ShippingAddress shippingAddress = shippingAddressRepository.findByNameAndAccount_AccountId(checkoutRequest.getAddressName(), account.getAccountId())
                .orElse(null);

        if (billingAddress != null) {
            setShippingFromBilling(salesOrder, billingAddress, checkoutRequest);
            log.info("billing address");

        } else if (shippingAddress != null) {
            setShippingFromShipping(salesOrder, shippingAddress, checkoutRequest);
        } else if (addressDetails != null) {
            setShippingFromAddressDetails(salesOrder, addressDetails, checkoutRequest);
        } else {
            throw new RuntimeException("No valid address found for order");
        }

        return salesOrder;
    }

    private void setShippingFromBilling(SalesOrder salesOrder, BillingAddress billingAddress, CheckoutRequestDto dto) {
         salesOrder.setShippingId(billingAddress.getId());
        salesOrder.setShippingAddressLine1(billingAddress.getAddressLine1());
        salesOrder.setShippingAddressLine2(billingAddress.getAddressLine2());
        salesOrder.setShippingCity(billingAddress.getCity());
        salesOrder.setShippingState(billingAddress.getState());
        salesOrder.setShippingZipCode(billingAddress.getZipCode());
        salesOrder.setShippingCountry(dto.getShippingCountry() != null ? dto.getShippingCountry() : "USA");
        salesOrder.setShippingRecipientName(dto.getShippingRecipientName());
        salesOrder.setShippingPhoneNumber(dto.getShippingPhoneNumber());
        salesOrder.setCustomerNotes(dto.getCustomerNotes());
    }

    private void setShippingFromShipping(SalesOrder salesOrder, ShippingAddress shippingAddress, CheckoutRequestDto dto) {
        salesOrder.setShippingId(shippingAddress.getId());
        salesOrder.setShippingAddressLine1(shippingAddress.getAddressLine1());
        salesOrder.setShippingAddressLine2(shippingAddress.getAddressLine2());
        salesOrder.setShippingCity(shippingAddress.getCity());
        salesOrder.setShippingState(shippingAddress.getState());
        salesOrder.setShippingZipCode(shippingAddress.getZipCode());
        salesOrder.setShippingCountry(dto.getShippingCountry() != null ? dto.getShippingCountry() : "USA");
        salesOrder.setShippingRecipientName(dto.getShippingRecipientName());
        salesOrder.setShippingPhoneNumber(dto.getShippingPhoneNumber());
        salesOrder.setCustomerNotes(dto.getCustomerNotes());
    }

    private void setShippingFromAddressDetails(SalesOrder salesOrder, AddressDetails addressDetails, CheckoutRequestDto dto) {
        salesOrder.setShippingId(addressDetails.getId());
        salesOrder.setShippingAddressLine1(addressDetails.getAddressLine1());
        salesOrder.setShippingAddressLine2(addressDetails.getAddressLine2());
        salesOrder.setShippingCity(addressDetails.getCity());
        salesOrder.setShippingState(addressDetails.getState());
        salesOrder.setShippingZipCode(addressDetails.getZipCode());
        salesOrder.setShippingCountry(dto.getShippingCountry() != null ? dto.getShippingCountry() : "USA");
        salesOrder.setShippingRecipientName(dto.getShippingRecipientName());
        salesOrder.setShippingPhoneNumber(dto.getShippingPhoneNumber());
        salesOrder.setCustomerNotes(dto.getCustomerNotes());
    }

@Override
    public SalesOrderDto getOrderDetails(Long orderId) {
        SalesOrder salesOrder = salesOrderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found with ID: " + orderId));
        return salesOrderMapper.toDto(salesOrder);
    }

    @Transactional
    @Override
    public MessageToAll updateOrderItems(Long orderId, String adminEmail, List<UpdateOrderItemDto> updates) {
        SalesOrder salesOrder = salesOrderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));
        User admin = infoService.getUser(adminEmail);

        if (!admin.getAccount().getAccountType().equals("ADMIN")) {
            throw new RuntimeException("Only admins can update orders");
        }

        for (UpdateOrderItemDto update : updates) {
            SaleOrderItem item = saleOrderItemRepository.findById(update.getItemId())
                    .orElseThrow(() -> new RuntimeException("Item not found"));
            if (update.getQuantity() > item.getProductBatch().getQuantity()) {
                throw new RuntimeException("Insufficient quantity");
            }
            item.setOrderQuantity(update.getQuantity());
            item.setTotalPrice(item.getUnitPrice().multiply(BigDecimal.valueOf(update.getQuantity())));
            saleOrderItemRepository.save(item);
        }

        return new MessageToAll<>("Updated order");
    }


    // secound minute hour everyday every month * any day ?
@Scheduled(cron = "0 * * * * ?") // Run daily at 2 AM    every minute -> cron = "0 * * * * ?"
@Transactional
@Override
public void checkAndProcessBackorders() throws IOException {
    log.info("⏳ Starting scheduled job to process pending backorders...");
    List<BackorderItem> pendingBackorders = backorderItemRepo.findByStatusOrderByCreatedAtAsc(BackorderStatus.PENDING);

    for (BackorderItem bo : pendingBackorders) {
        Products product = bo.getProduct();

        List<ProductBatch> availableBatches = productBatchRepo.
                findAvailableProductBatchesForAddToCart(product, LocalDate.now());

        int remainingQty = bo.getRemainingQuantity();
        SalesOrder order = bo.getOrder();
        BigDecimal fulfilledAmount = BigDecimal.ZERO;
        List<SaleOrderItem> newSaleOrderItems = new ArrayList<>();

        for (ProductBatch pb : availableBatches) {
            if (remainingQty <= 0) break;

            int take = Math.min(pb.getQuantity(), remainingQty);
            if (take > 0) {
                // إنشاء عنصر جديد لطلب البيع
                SaleOrderItem oi = new SaleOrderItem();
                oi.setSalesOrder(order);
                oi.setProduct(product);
                oi.setProductBatch(pb);
                oi.setQuantity(take);
                oi.setUnitPrice(product.getUnitPrice() != null ? product.getUnitPrice() : BigDecimal.ZERO);
                oi.setTotalPrice(oi.getUnitPrice().multiply(BigDecimal.valueOf(take)));
                newSaleOrderItems.add(oi);

                fulfilledAmount = fulfilledAmount.add(oi.getTotalPrice());


                remainingQty -= take;

                ProductLifeCycleEventDto reserveEvent = new ProductLifeCycleEventDto();
                reserveEvent.setProductId(product.getId());
                reserveEvent.setProductBatchId(pb.getId());
                reserveEvent.setEventType(ProductLifecycleEventType.PICKED_FOR_ORDER);
                reserveEvent.setPerformedBy("system");
                reserveEvent.setEventTimestamp(LocalDateTime.now());
                reserveEvent.setQuantity(take);
                eventPublisher.publishEvent(reserveEvent);

                log.info("✅ Fulfilled {} units of backorder ID {} for product '{}' from batch {}",
                        take, bo.getId(), product.getItemName(), pb.getId());
            }
        }

        if (!newSaleOrderItems.isEmpty()) {
            saleOrderItemRepository.saveAll(newSaleOrderItems);
            order.getItems().addAll(newSaleOrderItems);
        }

        if (remainingQty == 0) {
            bo.setStatus(BackorderStatus.FULFILLED);
            log.info("✅ Backorder ID {} fully fulfilled.", bo.getId());
        } else {
            log.warn("❌ Unable to fulfill backorder ID {} completely. Remaining: {}", bo.getId(), remainingQty);
        }
        bo.setRemainingQuantity(remainingQty);
        backorderItemRepo.save(bo);

        if (fulfilledAmount.compareTo(BigDecimal.ZERO) > 0) {
            BigDecimal discountedAmount = applyDiscount(fulfilledAmount, order.getAccount());
            String notificationType;

            if (PaymentMethod.WALLET.equals(order.getPaymentMethod())) {
                if (walletService.canAutoPay(order.getAccount().getWallet(), discountedAmount)) {
                    walletService.deductAmount(order.getAccount().getWallet(), discountedAmount);
                    order.setPaidAmount(order.getPaidAmount().add(discountedAmount));
                    order.setRemainingAmount(order.getRemainingAmount().subtract(discountedAmount));
                    notificationType = "SUCCESSFUL_WALLET_PAY";
                } else {
                    order.setRemainingAmount(order.getRemainingAmount().add(discountedAmount));
                    notificationType = "PAYMENT_REQUIRED";
                }
            } else if (PaymentMethod.TERMS.equals(order.getPaymentMethod())) {
                order.setRemainingAmount(order.getRemainingAmount().add(discountedAmount));
                notificationType = "ADDED_TO_TERMS";
            } else {
                order.setRemainingAmount(order.getRemainingAmount().add(discountedAmount));
                notificationType = "PAYMENT_REQUIRED";
            }

            salesOrderRepository.save(order);
           notificationService.sendBackorderFulfillmentNotification(order, newSaleOrderItems, notificationType);
            log.info("Sent notification for backorder fulfillment in order ID {}. Type: {}",
                    order.getId(), notificationType);
        }
    }
    log.info("✅ Backorder processing job finished.");
}
    @Override
    @Transactional
    public void processSuccessfulPayment(Long orderId) throws IOException {
        SalesOrder salesOrder = salesOrderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        salesOrder.setPaidAmount(salesOrder.getRemainingAmount());
        salesOrder.setRemainingAmount(salesOrder.getRemainingAmount().subtract(salesOrder.getRemainingAmount()));
        // إذا أصبح المبلغ المتبقي صفراً، يمكنك تغيير حالة الطلب إذا كان هذا هو المنطق المطلوب
        if (salesOrder.getRemainingAmount().compareTo(BigDecimal.ZERO) <= 0) {
            salesOrder.setApprovalStatus(ApprovalStatus.APPROVED);
            salesOrder.setOrderStatus(OrderStatus.PROCESSING);
        }


        List<SaleOrderItem> nopaidItems = salesOrder
                .getItems().stream().filter(saleOrderItem -> !saleOrderItem.isApproved()).collect(Collectors.toList());


        // هنا يجب أن تستخدم Admin المستخدم الذي قام بالعملية وليس من الإيميل
        User admin = infoService.getUser("Mnafea@antardrugs.com");

        Shipment shipment = shipmentService.createAndPrepareShipment(salesOrder,
                nopaidItems.stream().findFirst().get().getProductBatch(), admin.getEmail()); // قد تحتاج لتغيير هذا المنطق ليتعامل مع عدة دفعات
        salesOrder.getShipment().add(shipment);

        Invoice invoice = invoiceService.createInvoice(nopaidItems,salesOrder, admin.getAccount());
        if (invoice == null) {
            throw new RuntimeException("Error create invoice");
        }

        salesOrder.getInvoice().add(invoice);

        salesOrderRepository.save(salesOrder); // حفظ كل التغييرات مرة واحدة

        // 3. نشر الحدث الذي سيتم إرساله إلى Kafka
        for (SaleOrderItem item : nopaidItems) {
            if (item.getProductBatch() == null) continue;
            ProductShippedEvent shippedEvent = new ProductShippedEvent();
            shippedEvent.setOrderId(salesOrder.getId());
            shippedEvent.setProductBatchId(item.getProductBatch().getId());
            shippedEvent.setFromDuns(admin.getAccount().getDunsNumber());
            shippedEvent.setToDuns(salesOrder.getAccount().getDunsNumber());
            shippedEvent.setQuantity(item.getQuantity());
            shippedEvent.setReceivedUnderDSCSA(validateDSCSACompliance(admin.getAccount(), item.getProductBatch()));
            eventPublisher.publishEvent(shippedEvent);

            item.setApproved(true);
            item.setApprovedBy(admin);
        }
        saleOrderItemRepository.saveAll(nopaidItems); // حفظ التحديثات على العناصر

        log.info("Order processed for payment approval and shipment events published for order ID: {}", orderId);
    }
}