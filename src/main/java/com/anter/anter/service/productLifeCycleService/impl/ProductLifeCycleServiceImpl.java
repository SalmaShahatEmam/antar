package com.anter.anter.service.productLifeCycleService.impl;

import com.anter.anter.dto.products.InventoryTransactionsDto;
import com.anter.anter.dto.products.productEventDto.ProductLifeCycleEventDto;
import com.anter.anter.mapper.ProductLifecycleEventMapper;
import com.anter.anter.model.products.ProductBatch;
import com.anter.anter.model.products.ProductLifecycleEvent;
import com.anter.anter.model.products.Products;
import com.anter.anter.jpaRepo.ProductBatchRepo;
import com.anter.anter.jpaRepo.ProductLifecycleEventRepo;
import com.anter.anter.jpaRepo.ProductsRepo;
import com.anter.anter.service.kafkaService.producers.InventoryProducer;
import com.anter.anter.service.productLifeCycleService.ProductLifeCycleService;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

import java.time.LocalDateTime;
import java.util.UUID;

@ConditionalOnProperty(
        value = "spring.kafka.enabled",
        havingValue = "false"
)
@Service
@Slf4j
public class ProductLifeCycleServiceImpl implements ProductLifeCycleService {
    private final ProductBatchRepo productBatchRepo;
    private final ProductLifecycleEventRepo productLifecycleEventRepo;
    private final InventoryProducer inventoryProducer; // لإرسال حدث المخزون

    // حقن MapStruct Mapper
    private final ProductLifecycleEventMapper lifecycleEventMapper;
    private final ProductsRepo productsRepo;
    private final ApplicationEventPublisher applicationEventPublisher;

    @Autowired
    public ProductLifeCycleServiceImpl(ApplicationEventPublisher applicationEventPublisher,ProductsRepo productsRepo,ProductBatchRepo productBatchRepo,
                                       ProductLifecycleEventRepo productLifecycleEventRepo,
                                       InventoryProducer inventoryProducer,
                                       ProductLifecycleEventMapper lifecycleEventMapper) {
        this.applicationEventPublisher=applicationEventPublisher;
        this.productBatchRepo = productBatchRepo;
        this.productsRepo = productsRepo;
        this.productLifecycleEventRepo = productLifecycleEventRepo;
        this.inventoryProducer = inventoryProducer;
        this.lifecycleEventMapper = lifecycleEventMapper;
    }

    @Override
    @Transactional
    public void processLifecycleEvent(ProductLifeCycleEventDto event) {
        if (event.getProductId() == null) {
            log.error("Invalid lifecycle event: productId is null for event type {}", event.getEventType());
            throw new IllegalArgumentException("Product ID must not be null");
        }

        // Fetch Product and ProductBatch (if exists) to save the lifecycle event record
        Products products = productsRepo.findById(event.getProductId())
                .orElseThrow(() -> new RuntimeException("Product not found for ID: " + event.getProductId()));
        ProductBatch batch = null;
        if (event.getProductBatchId() != null) {
            batch = productBatchRepo.findById(event.getProductBatchId())
                    .orElseThrow(() -> new RuntimeException("ProductBatch not found for ID: " + event.getProductBatchId()));
        }

        // Save the ProductLifecycleEvent entity as a historical record
        ProductLifecycleEvent evEntity = lifecycleEventMapper.toProductLifecycleEvent(event);
        evEntity.setProductBatch(batch);
        evEntity.setProduct(products);
        evEntity.setPerformedBy(event.getPerformedBy());
        evEntity.setEventTimestamp(LocalDateTime.now());
        productLifecycleEventRepo.save(evEntity);
        log.info("Saved ProductLifecycleEvent for product ID {}, batch ID {}, event type {}",
                event.getProductId(), event.getProductBatchId(), event.getEventType());

        // **The correct and only responsibility of this method:**
        // Create an InventoryTransactionsDto and send it to the Kafka producer.
        InventoryTransactionsDto inv = new InventoryTransactionsDto();
        inv.setProductId(event.getProductId());
        inv.setProductBatchId(event.getProductBatchId());
        inv.setQuantity(event.getQuantity() == null ? 0 : event.getQuantity());
        inv.setTransactionDate(LocalDateTime.now());
        inv.setReference("Lifecycle:" + event.getEventType());
        // Fix: Use event ID if available, otherwise generate a new one
        inv.setExternalReference(event.getId() != null ? event.getId().toString() : UUID.randomUUID().toString());

        // Use a single switch statement to map lifecycle events to transaction types
        switch (event.getEventType()) {
            case RECEIVED_IN_WAREHOUSE:
            case RETURNED_TO_WAREHOUSE:
                inv.setType("IN");
                break;
            case PICKED_FOR_ORDER:
            case ADDED_TO_CART:
                inv.setType("RESERVED");
                break;
            case PACKED_FOR_SHIPMENT:
                inv.setType("STATUS_UPDATE"); // Or "OUT" if a quantity change is intended. User's logic here is a bit ambiguous. I'll stick to the user's provided logic and make a note.
                break;
            case SHIPPED_OUT:
            case SOLD_TO_CUSTOMER:
                inv.setType("OUT");
                break;
            case REMOVED_FROM_CART:
                inv.setType("UNRESERVED");
                break;
            default:
                log.warn("Unhandled lifecycle event type: {}", event.getEventType());
                return;
        }

        applicationEventPublisher.publishEvent(inv);
        log.info("Sent InventoryTransactionsDto for product ID {}, batch ID {}, type {}",
                inv.getProductId(), inv.getProductBatchId(), inv.getType());
    }
    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void handleLifeCycleEvent(InventoryTransactionsDto event) {
        System.out.println("🔥 Sending to Kafka after transaction commit...");
        try {
            inventoryProducer.send(event);

        }catch (Exception e){
            throw  e;
        }
    }
}
