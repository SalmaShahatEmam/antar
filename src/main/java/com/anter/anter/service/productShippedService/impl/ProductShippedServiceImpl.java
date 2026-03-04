package com.anter.anter.service.productShippedService.impl;

import com.anter.anter.dto.products.productEventDto.EpcisGenerationEvent;
import com.anter.anter.dto.products.productEventDto.ProductLifeCycleEventDto;
import com.anter.anter.dto.products.productEventDto.ProductShippedEvent;
import com.anter.anter.mapper.ProductTraceabilityMapper;
import com.anter.anter.mapper.TransactionStatementMapper;
import com.anter.anter.model.products.*;
import com.anter.anter.jpaRepo.ProductBatchRepo;
import com.anter.anter.jpaRepo.ProductLifecycleEventRepo;
import com.anter.anter.jpaRepo.ProductTraceabilityRepo;
import com.anter.anter.jpaRepo.TransactionStatementRepo;
import com.anter.anter.service.kafkaService.producers.InventoryProducer;
import com.anter.anter.service.productLifeCycleService.ProductLifeCycleService;
import com.anter.anter.service.productShippedService.ProductShippedService;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@ConditionalOnProperty(
        value = "spring.kafka.enabled",
        havingValue = "false"
)
@Service
@Slf4j
public class ProductShippedServiceImpl implements ProductShippedService {
    @Autowired
    private  ProductBatchRepo productBatchRepo;
    @Autowired
    private  ProductTraceabilityRepo productTraceabilityRepo;
    @Autowired
    private  ProductLifecycleEventRepo productLifecycleEventRepo;
    @Autowired
    private  TransactionStatementRepo transactionStatementRepo;
    @Autowired
    private  InventoryProducer inventoryProducer; // لإرسال حدث المخزون
    @Autowired
    // حقن MapStruct Mappers
    private  ProductTraceabilityMapper traceabilityMapper;

    @Autowired
    private  TransactionStatementMapper transactionStatementMapper;
    @Autowired
    private ProductLifeCycleService productLifeCycleService;
    @Autowired
    private ApplicationEventPublisher applicationEventPublisher;


    @Transactional // ضمان أن جميع عمليات الحفظ تتم كمعاملة واحدة
    public void processShippedEvent(ProductShippedEvent event) {
        log.info("Processing Shipped Event for ProductBatch ID: {}", event.getProductBatchId());
        ProductBatch batch = productBatchRepo.findById(event.getProductBatchId())
                .orElseThrow(() -> new RuntimeException("ProductBatch not found for ID: " + event.getProductBatchId()));

        // Traceability
        ProductTraceability trace = traceabilityMapper.toProductTraceability(event);
        trace.setProductBatch(batch);
        trace.setNdcCode(batch.getProduct().getNdcCode());
        trace.setVerify(event.getReceivedUnderDSCSA());
        trace.setSerialNumber(batch.getSerialNumber());
        trace.setFromDuns(event.getFromDuns());
        trace.setToDuns(event.getToDuns());
        trace.setQuantity(event.getQuantity());
        productTraceabilityRepo.save(trace);

        // lifecycle event
        ProductLifeCycleEventDto lifecycleEvent = new ProductLifeCycleEventDto();
        lifecycleEvent.setProductBatchId(batch.getId());
        lifecycleEvent.setProductId(batch.getProduct().getId());
        lifecycleEvent.setEventType(ProductLifecycleEventType.SHIPPED_OUT);
        lifecycleEvent.setEventTimestamp(LocalDateTime.now());
        lifecycleEvent.setPerformedBy(event.getFromDuns());
        lifecycleEvent.setQuantity(event.getQuantity());
        productLifeCycleService.processLifecycleEvent(lifecycleEvent);

        // transaction statement
        TransactionStatement ts = transactionStatementMapper.toTransactionStatement(event);
        ts.setProductBatch(batch);
        ts.setLegalPossession(true);
        ts.setAuthorizedTradingPartner(true);
        ts.setReceivedUnderDSCSA(event.getReceivedUnderDSCSA());
        ts.setComment("Shipped from " + event.getFromDuns() + " to " + event.getToDuns());
        transactionStatementRepo.save(ts);


        applicationEventPublisher.publishEvent(new EpcisGenerationEvent(this, batch.getId(), "shipped"));
    }
}

