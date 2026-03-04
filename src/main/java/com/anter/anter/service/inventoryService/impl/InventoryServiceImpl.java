package com.anter.anter.service.inventoryService.impl;

import com.anter.anter.annotaion.Audited;
import com.anter.anter.dto.products.InventoryTransactionsDto;
import com.anter.anter.model.order.ReserveProduct;
import com.anter.anter.model.order.enums.BatchStatus;
import com.anter.anter.model.products.InventoryTransaction;
import com.anter.anter.model.products.ProductBatch;
import com.anter.anter.model.products.Products;
import com.anter.anter.jpaRepo.InventoryTransactionRepo;
import com.anter.anter.jpaRepo.ProductBatchRepo;
import com.anter.anter.jpaRepo.ProductsRepo;
import com.anter.anter.jpaRepo.ReserveProductRepo;
import com.anter.anter.service.inventoryService.InventoryService;
import jakarta.persistence.EntityManager;
import jakarta.persistence.LockModeType;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
@Slf4j
public class InventoryServiceImpl implements InventoryService {
    private final ProductBatchRepo productBatchRepo;
    private final ProductsRepo productsRepo;
    private final InventoryTransactionRepo txRepo;
    private final EntityManager entityManager;
    private final ReserveProductRepo reserveProductRepo;

    @Autowired
    public InventoryServiceImpl(ReserveProductRepo reserveProductRepo,EntityManager entityManager,ProductsRepo productsRepo,ProductBatchRepo productBatchRepo, InventoryTransactionRepo txRepo) {
        this.productBatchRepo = productBatchRepo;
        this.reserveProductRepo=reserveProductRepo;
        this.txRepo = txRepo;
        this.productsRepo=productsRepo;
        this.entityManager =entityManager;
    }

    @Override
    @Transactional
    @Audited(
            successActionType = "CREATE INVENTORY EVENT",
            successGetReason = "'Created inventory event for batch ID: ' + #ev.productBatchId",
            failedActionType = "FAILED INVENTORY EVENT",
            failureGetReason = "'ProductBatch not found with ID: ' + #ev.productBatchId"
    )

    public void processEvent(InventoryTransactionsDto ev) {
        // Validate required fields
        if (ev.getProductId() == null) {
            log.error("Invalid inventory transaction: productId is null for type {}", ev.getType());
            throw new IllegalArgumentException("Product ID must not be null");
        }

        // Handle transactions without a specific batch (e.g., backorder items)
        if (ev.getProductBatchId() == null) {
            log.info("Skipping inventory update for transaction with null productBatchId, product ID {}, type {}",
                    ev.getProductId(), ev.getType());

            Products product = productsRepo.findById(ev.getProductId())
                    .orElseThrow(() -> new RuntimeException("Product not found for ID: " + ev.getProductId()));

            // Save transaction for auditing purposes only
            InventoryTransaction tx = new InventoryTransaction();
            tx.setProduct(product);
            tx.setProductBatch(null); // No batch for backorder items
            tx.setQuantity(ev.getQuantity());
            tx.setType(ev.getType());
            tx.setReference(ev.getReference() != null ? ev.getReference() : "Manual");
            tx.setTransactionDate(ev.getTransactionDate() != null ? ev.getTransactionDate() : LocalDateTime.now());
            tx.setExternalReference(ev.getExternalReference() != null ? ev.getExternalReference() : UUID.randomUUID().toString());
            txRepo.save(tx);
            log.info("Saved InventoryTransaction for product ID {}, type {}, no batch", ev.getProductId(), ev.getType());
            return; // Exit here as no batch-specific inventory update is needed
        }

        ProductBatch batch = entityManager.find(ProductBatch.class, ev.getProductBatchId(), LockModeType.PESSIMISTIC_WRITE);
        if (batch == null) {
            throw new RuntimeException("ProductBatch not found for ID: " + ev.getProductBatchId());
        }


        int currentQty = batch.getQuantity() != null ? batch.getQuantity() : 0;
        int newQty = currentQty;

        switch (ev.getType()) {
            case "IN" -> {
                 newQty = currentQty + ev.getQuantity();
                batch.setLastInventoryType("RECEIVED_IN_WAREHOUSE");
                productBatchRepo.save(batch);

                log.info("IN transaction: updated batch {} quantity to {}", batch.getId(), newQty);
            }
            case "OUT" -> {
                if (currentQty < ev.getQuantity()) {
                    throw new RuntimeException("Insufficient quantity for ProductBatch ID: " + batch.getId());
                }
                if(currentQty==ev.getQuantity())batch.setLastInventoryType("SHIPPED_OUT");
                newQty = currentQty - ev.getQuantity();
                batch.setQuantity(newQty);
                productBatchRepo.save(batch);
             List<ReserveProduct> reserveProducts =  reserveProductRepo.findAllByProductBatch(batch);
             reserveProductRepo.deleteAllById(reserveProducts.stream().map(ReserveProduct::getId).collect(Collectors.toList()));
                log.info("OUT transaction: updated batch {} quantity to {}", batch.getId(), newQty);
            }
            case "RESERVED" -> {
                if (currentQty > ev.getQuantity()) {
                    ReserveProduct reservedBatch = new ReserveProduct();
                    reservedBatch.setQuantity(ev.getQuantity());
                    reservedBatch.setProductBatch(batch);
                    reservedBatch.setStatus(BatchStatus.RESERVED); // حالتها محجوزة
                    reserveProductRepo.save(reservedBatch);
                    log.info("RESERVED transaction: created new reserved batch {} for {} units from parent batch {}",
                            reservedBatch.getId(), ev.getQuantity(), batch.getId());

                    batch.setQuantity(newQty);
                    batch.setLastInventoryType("RECEIVED_IN_WAREHOUSE");
                    productBatchRepo.save(batch);
                } else if (currentQty < ev.getQuantity() || currentQty==ev.getQuantity()) {
                    batch.setQuantity(newQty);
                    batch.setLastInventoryType("RESERVED");
                    productBatchRepo.save(batch);
                }
            }
            case "UNRESERVED" -> {


                List<ReserveProduct> reservations =reserveProductRepo.findAllByProductBatch(batch);
                if (reservations.isEmpty()) {
                    log.warn("No reserved products found for batch: {}", batch.getId());
                    return; // لا يوجد شيء لإلغاء حجزه
                }

                int quantityToUnreserve = ev.getQuantity();

                for (ReserveProduct reservedItem : reservations) {
                    if (quantityToUnreserve <= 0) break;

                    int unreservedFromThisItem = Math.min(quantityToUnreserve, reservedItem.getQuantity());

                    // 3. قم بتحديث كمية الدفعة الأم
                    int newParentQty = batch.getQuantity() + unreservedFromThisItem;
                    batch.setQuantity(newParentQty);

                    // 4. قلل الكمية في كيان الحجز
                    int newReservedQty = reservedItem.getQuantity() - unreservedFromThisItem;
                    reservedItem.setQuantity(newReservedQty);

                    // 5. احفظ التغييرات واحذف الحجوزات الفارغة
                    if (newReservedQty <= 0) {
                        reserveProductRepo.delete(reservedItem);
                    } else {
                        reserveProductRepo.save(reservedItem);
                    }

                    quantityToUnreserve -= unreservedFromThisItem;
                    log.info("UNRESERVED transaction: returned {} units from reserved item {} to parent batch {}",
                            unreservedFromThisItem, reservedItem.getId(), batch.getId());
                }

                // 6. احفظ التحديث على الدفعة الأم
                batch.setLastInventoryType("RECEIVED_IN_WAREHOUSE");
                productBatchRepo.save(batch);

                log.info("UNRESERVED transaction: returned {} units from batch {} to parent batch ",
                        ev.getQuantity(), batch.getId());
            }
            case "STATUS_UPDATE" -> {
                if (ev.getReference() == null) {
                    throw new IllegalArgumentException("Reference must be provided for STATUS_UPDATE transaction");
                }
                batch.setLastInventoryType(ev.getReference());
                productBatchRepo.save(batch);

            }
            case "ADJUSTMENT" -> {
                newQty = ev.getQuantity() > 0 ? currentQty + ev.getQuantity() : currentQty - Math.abs(ev.getQuantity());
                if (newQty < 0) {
                    throw new RuntimeException("Adjustment leads to negative quantity for ProductBatch ID: " + batch.getId());
                }
                batch.setQuantity(newQty);
                productBatchRepo.save(batch);
            }
            default -> throw new IllegalArgumentException("Unknown transaction type: " + ev.getType());
        }

        Products product = productsRepo.findById(batch.getProduct().getId())
                .orElseThrow(() -> new RuntimeException("Product not found for ID: " + batch.getProduct().getId()));

        Integer totalQuantity = productBatchRepo.sumQuantitiesByProduct(product, LocalDate.now());
        product.setInitialQuantity(totalQuantity != null ? totalQuantity : 0);
        productsRepo.save(product);

        InventoryTransaction tx = new InventoryTransaction();
        tx.setProductBatch(batch);
        tx.setProduct(product);
        tx.setQuantity(ev.getQuantity());
        tx.setType(ev.getType());
        tx.setReference(ev.getReference() != null ? ev.getReference() : "Manual");
        tx.setTransactionDate(ev.getTransactionDate() != null ? ev.getTransactionDate() : LocalDateTime.now());
        tx.setExternalReference(ev.getExternalReference() != null ? ev.getExternalReference() : UUID.randomUUID().toString());
        txRepo.save(tx);

        log.info("Inventory updated for ProductBatch {}: {} -> {}", batch.getId(), currentQty, newQty);
    }

}
