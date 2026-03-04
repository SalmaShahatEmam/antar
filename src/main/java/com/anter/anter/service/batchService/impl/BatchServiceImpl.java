package com.anter.anter.service.batchService.impl;

import com.anter.anter.annotaion.Audited;
import com.anter.anter.dto.products.BatchDto;
import com.anter.anter.dto.products.ProductBatchesDto;
import com.anter.anter.dto.products.productEventDto.ProductRecievedEvent;
import com.anter.anter.dto.user.messageModel.MessageToAll;
import com.anter.anter.jpaRepo.*;
import com.anter.anter.mapper.BatchMapper;
import com.anter.anter.mapper.ProductBatchMapper;
import com.anter.anter.mapper.SupplierMapper;
import com.anter.anter.model.products.*;
import com.anter.anter.model.users.Account;
import com.anter.anter.service.batchService.BatchService;
import com.anter.anter.service.epcisService.EpcisService;
import com.anter.anter.service.kafkaService.producers.InventoryProducer;
import com.anter.anter.service.kafkaService.producers.ReceivedProducer;
import com.anter.anter.service.palletService.PalletService;
import com.anter.anter.service.supplierService.SupplierService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Optional;


@ConditionalOnProperty(
        value = "spring.kafka.enabled",
        havingValue = "false"
)
@Slf4j
@Service
public class BatchServiceImpl implements BatchService {
    private final BatchRepo batchRepo;
    private final ProductBatchRepo productBatchRepo;
    private final ProductBatchMapper productBatchMapper;
    private final ProductTraceabilityRepo productTraceabilityRepo;
    private final BatchMapper batchMapper;
    private final WarehouseRepo warehouseRepo;
    private InventoryProducer inventoryProducer;
    private final ProductsRepo productsRepo;
    private final ReceivedProducer receivedProducer;
    private final SupplierService supplierService;
    private final ProductLifecycleEventRepo productLifecycleEventRepo;
    private final TransactionStatementRepo transactionStatementRepo;
    private final PalletRepo palletRepo;
    private final PrefferedupplierRepo prefferedupplierRepo;
    private final  PalletService palletService;
    private final SupplierMapper supplierMapper;
    private final ApplicationEventPublisher applicationEventPublisher;
    private final EpcisService epcisService;

    @Autowired
    BatchServiceImpl(SupplierService supplierService,ApplicationEventPublisher applicationEventPublisher,
                     EpcisService epcisService, SupplierMapper supplierMapper, PalletService palletService, PalletRepo palletRepo, ReceivedProducer receivedProducer, ProductBatchMapper productBatchMapper, ProductBatchRepo productBatchRepo, BatchRepo batchRepo, BatchMapper batchMapper, WarehouseRepo warehouseRepo, ProductTraceabilityRepo productTraceabilityRepo, InventoryProducer inventoryProducer, TransactionStatementRepo transactionStatementRepo, ProductsRepo productsRepo, ProductLifecycleEventRepo productLifecycleEventRepo, PrefferedupplierRepo prefferedupplierRepo) {
     this.supplierService = supplierService;
      this.supplierMapper=supplierMapper;
      this.epcisService=epcisService;
       this.palletRepo=palletRepo;
       this.palletService=palletService;
        this.receivedProducer =receivedProducer;
        this.productBatchMapper = productBatchMapper;
        this.batchMapper = batchMapper;
        this.batchRepo = batchRepo;
        this.warehouseRepo = warehouseRepo;
        this.productBatchRepo = productBatchRepo;
        this.productTraceabilityRepo = productTraceabilityRepo;
        this.inventoryProducer = inventoryProducer;
        this.productsRepo = productsRepo;
        this.productLifecycleEventRepo = productLifecycleEventRepo;
        this.transactionStatementRepo = transactionStatementRepo;
        this.prefferedupplierRepo = prefferedupplierRepo;
        this.applicationEventPublisher = applicationEventPublisher;
    }

    @Audited(successActionType = "CREATED BATCH",
            failedActionType = "FAILED BATCH",
            successGetReason = "'Created batch with name: ' + #batchDto.lotNumber", failureGetReason = "'Tried to create duplicated batch: ' + #batchDto.lotNumber")
    @Override
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public MessageToAll addBatch(BatchDto batchDto) throws Exception {
        try {
            Optional<Batch> batchOptional = batchRepo.findByLotNumber(batchDto.getLotNumber());
            if (batchOptional.isPresent()) throw new RuntimeException("Batch already exists with this lot number");

            Warehouse warehouse = warehouseRepo.findById(batchDto.getWarehouseId())
                    .orElseThrow(() -> new RuntimeException("Warehouse not found"));

            PrefferedSupplier supplier =
                    prefferedupplierRepo.findById(batchDto.getPrefferedSupplierId()).orElseThrow(() -> new RuntimeException("Don\'t find suppliers"));

            // Manual verification of supplier certificates
            validateSupplierCertificates(supplier);
            Batch batch = batchMapper.toCore(batchDto);
            batch.setWarehouse(warehouse);
            batch.setPrefferedSupplier(supplier);

            Batch savedBatch = batchRepo.saveAndFlush(batch);

            if (batchDto.getProductBatches() != null) {
                for (ProductBatchesDto productBatchDto : batchDto.getProductBatches()) {
                    log.info("Processing ProductBatch: quantity = {}, productId = {}", productBatchDto.getQuantity(), productBatchDto.getProductId());
                    ProductBatch productBatch = productBatchMapper.toCore(productBatchDto);
                    log.info("Mapped ProductBatch: quantity = {}", productBatch.getQuantity());
                    productBatch.setBatch(savedBatch);

                    productBatch.setProduct(productsRepo.findById(productBatchDto.getProductId())
                            .orElseThrow(() -> new RuntimeException("Product not found for ID: " + productBatchDto.getProductId())));

                    if (productBatch.getExpiryDate() != null && productBatch.getExpiryDate().isBefore(LocalDate.now())) {
                        throw new RuntimeException("Cannot add product with expired date: " + productBatch.getExpiryDate());
                    }

                    if (productBatchDto.getPallet() != null && productBatchDto.getPallet().getSscc() != null) {
                        Pallets pallet = palletRepo.findBySscc(productBatchDto.getPallet().getSscc())
                                .orElseGet(() -> palletService.createPallet(productBatchDto.getPallet()));
                        productBatch.setPallet(pallet);
                    }
                    Integer initialQuantity = productBatchDto.getQuantity(); // كمية المرسل من DTO
                    productBatch.setQuantity(0); // تعيين الكمية عند الحفظ
                    ProductBatch savedProductBatch = productBatchRepo.saveAndFlush(productBatch);


                    ProductRecievedEvent receivedEvent = new ProductRecievedEvent();
                    receivedEvent.setProductBatchId(savedProductBatch.getId());
                    receivedEvent.setFromDuns(supplier.getDunsNumber());
                    receivedEvent.setToDuns(warehouse.getDunsNumber());
                    receivedEvent.setQuantity(initialQuantity);
                    receivedEvent.setReceivedDate(LocalDateTime.now(ZoneId.of("America/New_York")));
                    receivedEvent.setSerialNumber(savedProductBatch.getSerialNumber());
                    receivedEvent.setComment(batchDto.getComment());
                    receivedEvent.setReceivedUnderDSCSA(validateDSCSACompliance(supplier, savedProductBatch)); // Dynamic check
                    // Send AFTER COMMIT
                    applicationEventPublisher.publishEvent(receivedEvent);
                }
            }

            return new MessageToAll<>("Created batch successfully and recorded initial receipt events", batchMapper.toDtoOnly(savedBatch));
        } catch (Exception e) {
            log.error("Failed to add batch", e);
            throw new RuntimeException("Something went wrong while adding batch: " + e.getMessage());
        }
    }
    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    @Override
    public void handleProductReceivedEvent(ProductRecievedEvent event) {
        System.out.println("🔥 Sending to Kafka after transaction commit...");

        try {
            receivedProducer.send(event);
        }catch (Exception e){
            throw  e;
        }
    }
    private boolean validateDSCSACompliance(PrefferedSupplier supplier, ProductBatch productBatch) {
        // Check supplier certificates manually
        Account account = supplier.getAccount();
        if (account == null) throw new RuntimeException("Supplier account not found");

        // Validate required certificates
        if (account.getBusinessLicence() == null || account.getBusinessLicenceExpirationDate() == null
                || account.getBusinessLicenceExpirationDate().isBefore(LocalDate.now())) {
            throw new RuntimeException("Invalid or expired business license for supplier: " + supplier.getDunsNumber());
        }
        if (account.getStatePharmacyLicence() == null || account.getStatePharmacyLicenseNumber() == null) {
            throw new RuntimeException("Missing state pharmacy license for supplier: " + supplier.getDunsNumber());
        }
        if (account.getDeaCertificate() == null || account.getDeaNumber() == null) {
            throw new RuntimeException("Missing DEA certificate for supplier: " + supplier.getDunsNumber());
        }
        if (account.getResaleCertificate() == null) {
            throw new RuntimeException("Missing resale certificate for supplier: " + supplier.getDunsNumber());
        }

        // Additional checks (e.g., verify against a regulatory database if integrated)
        return true; // Return true only if all checks pass
    }

    private void validateSupplierCertificates(PrefferedSupplier supplier) {
        // Manual validation logic
        Account account = supplier.getAccount();
        if (account == null) throw new RuntimeException("Supplier account not found");

        if (account.getBusinessLicenceExpirationDate() != null && account.getBusinessLicenceExpirationDate().isBefore(LocalDate.now())) {
            throw new RuntimeException("Supplier business license has expired: " + supplier.getDunsNumber());
        }
    }

}
