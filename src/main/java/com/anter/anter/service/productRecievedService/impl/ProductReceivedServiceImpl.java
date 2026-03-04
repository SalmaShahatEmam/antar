package com.anter.anter.service.productRecievedService.impl;

import com.anter.anter.dto.products.PrefferredSupplierDto;
import com.anter.anter.dto.products.productEventDto.EpcisGenerationEvent;
import com.anter.anter.dto.products.productEventDto.ProductLifeCycleEventDto;
import com.anter.anter.dto.products.productEventDto.ProductRecievedEvent;
import com.anter.anter.jpaRepo.ProductBatchRepo;
import com.anter.anter.jpaRepo.ProductTraceabilityRepo;
import com.anter.anter.jpaRepo.ProductsRepo;
import com.anter.anter.jpaRepo.TransactionStatementRepo;
import com.anter.anter.mapper.ProductTraceabilityMapper;
import com.anter.anter.mapper.SupplierMapper;
import com.anter.anter.model.products.*;
import com.anter.anter.model.users.Account;
import com.anter.anter.service.productLifeCycleService.ProductLifeCycleService;
import com.anter.anter.service.productRecievedService.ProductReceivedService;
import com.anter.anter.service.supplierService.SupplierService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.ZoneId;

@Slf4j
@Service
@ConditionalOnProperty(value = "spring.kafka.enabled",
        havingValue = "false")
public class ProductReceivedServiceImpl implements ProductReceivedService {
    private final ProductBatchRepo productBatchRepo;
    private final ProductTraceabilityRepo productTraceabilityRepo;
    private final SupplierService supplierService;
    private final TransactionStatementRepo transactionStatementRepo;
    private final SupplierMapper supplierMapper;
    private final ProductsRepo productsRepo;
    private final ProductLifeCycleService productLifeCycleService;
    private final ProductTraceabilityMapper traceabilityMapper;
    private final ApplicationEventPublisher applicationEventPublisher;

    @Autowired
    public ProductReceivedServiceImpl(ApplicationEventPublisher applicationEventPublisher, ProductBatchRepo productBatchRepo,
                                      ProductTraceabilityRepo productTraceabilityRepo, TransactionStatementRepo transactionStatementRepo,
                                      SupplierMapper supplierMapper, SupplierService supplierService,
                                      ProductLifeCycleService productLifeCycleService, ProductsRepo productsRepo,
                                      ProductTraceabilityMapper traceabilityMapper) {
        this.productBatchRepo = productBatchRepo;
        this.applicationEventPublisher = applicationEventPublisher;
        this.productTraceabilityRepo = productTraceabilityRepo;
        this.supplierService = supplierService;
        this.transactionStatementRepo = transactionStatementRepo;
        this.supplierMapper = supplierMapper;
        this.traceabilityMapper = traceabilityMapper;
        this.productLifeCycleService = productLifeCycleService;
        this.productsRepo = productsRepo;
    }

    @Override
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void processReceivedEvent(ProductRecievedEvent event) {
        ProductBatch productBatch = productBatchRepo.findById(event.getProductBatchId())
                .orElseThrow(() -> new RuntimeException("ProductBatch not found"));

        // تحديث traceability
        ProductTraceability traceability = traceabilityMapper.toProductTraceability(event);
        traceability.setProductBatch(productBatch);
        traceability.setVerify(event.getReceivedUnderDSCSA());
        traceability.setNdcCode(productBatch.getProduct().getNdcCode());
        traceability.setSerialNumber(event.getSerialNumber());
        traceability.setFromDuns(event.getFromDuns());
        traceability.setToDuns(event.getToDuns());
        traceability.setQuantity(event.getQuantity());
        productTraceabilityRepo.save(traceability);

        // تحديث ProductBatch
        int currentQty = productBatch.getQuantity() != null ? productBatch.getQuantity() : 0;
        productBatch.setQuantity(currentQty + event.getQuantity());
        productBatchRepo.save(productBatch);

        // تحديث Products aggregate
        Products product = productBatch.getProduct();
        product.setInitialQuantity(product.getInitialQuantity() + event.getQuantity());
        product.setInStockOnly(true);
        productsRepo.save(product);

        // إرسال lifecycle event
        ProductLifeCycleEventDto lifecycleEvent = new ProductLifeCycleEventDto();
        lifecycleEvent.setProductBatchId(productBatch.getId());
        lifecycleEvent.setProductId(product.getId());
        lifecycleEvent.setEventType(ProductLifecycleEventType.RECEIVED_IN_WAREHOUSE);
        lifecycleEvent.setEventTimestamp(event.getReceivedDate());
        lifecycleEvent.setPerformedBy(event.getFromDuns());
        lifecycleEvent.setQuantity(event.getQuantity());
        productLifeCycleService.processLifecycleEvent(lifecycleEvent);

        // سجل TransactionStatement
        TransactionStatement ts = new TransactionStatement();
        ts.setProductBatch(productBatch);
        ts.setShipmentDate(event.getReceivedDate());
        ts.setLegalPossession(event.getReceivedUnderDSCSA());
        ts.setAuthorizedTradingPartner(isAuthorizedTradingPartner(event.getFromDuns()));
        ts.setReceivedUnderDSCSA(event.getReceivedUnderDSCSA());
        ts.setComment(event.getComment());
        transactionStatementRepo.save(ts);
        applicationEventPublisher.publishEvent(new EpcisGenerationEvent(this, productBatch.getId(), "received"));

        log.info("✅ Processed received event: ProductBatch {} quantity now {}", productBatch.getId(), productBatch.getQuantity());
    }


    private boolean isAuthorizedTradingPartner(String dunsNumber) {
        try {
            PrefferredSupplierDto supplierDto = supplierService.getSupplierByDuns(dunsNumber);
            if (supplierDto == null) {
                log.warn("Supplier not found for DUNS: {}", dunsNumber);
                return false;
            }
            PrefferedSupplier supplier = supplierMapper.toCoreFromPrefer(supplierDto);
            return validateSupplierCertificates(supplier);
        } catch (Exception e) {
            log.error("Failed to validate supplier for DUNS: {}, error: {}", dunsNumber, e.getMessage(), e);
            return false;
        }
    }

    private boolean validateSupplierCertificates(PrefferedSupplier supplier) {
        Account account = supplier.getAccount();
        if (account == null) {
            log.warn("Supplier account not found for DUNS: {}", supplier.getDunsNumber());
            return false;
        }

        if (account.getBusinessLicenceExpirationDate() != null && account.getBusinessLicenceExpirationDate().isBefore(LocalDate.now(ZoneId.of("America/New_York")))) {
            log.warn("Supplier business license has expired: {}", supplier.getDunsNumber());
            return false;
        }
        if (account.getStatePharmacyLicence() == null || account.getStatePharmacyLicenseNumber() == null) {
            log.warn("Missing state pharmacy license for supplier: {}", supplier.getDunsNumber());
            return false;
        }
        if (account.getDeaCertificate() == null || account.getDeaNumber() == null) {
            log.warn("Missing DEA certificate for supplier: {}", supplier.getDunsNumber());
            return false;
        }
        if (account.getResaleCertificate() == null) {
            log.warn("Missing resale certificate for supplier: {}", supplier.getDunsNumber());
            return false;
        }
        return true;
    }
}