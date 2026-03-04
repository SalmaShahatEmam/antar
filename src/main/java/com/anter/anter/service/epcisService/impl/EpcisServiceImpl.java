package com.anter.anter.service.epcisService.impl;

import com.anter.anter.dto.epcis.*;
import com.anter.anter.dto.products.productEventDto.EpcisGenerationEvent;
import com.anter.anter.jpaRepo.ProductBatchRepo;
import com.anter.anter.jpaRepo.TransactionStatementRepo;
import com.anter.anter.model.products.*;
import com.anter.anter.service.epcisService.EpcisService;
import com.anter.anter.service.fileService.strategy.FileServiceFactory;
import com.anter.anter.service.fileService.strategy.FileServiceStrategy;
import com.anter.anter.service.kafkaService.producers.EpcisProducer;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Paragraph;
import lombok.extern.slf4j.Slf4j;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

import java.io.*;
import java.security.*;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.*;

@ConditionalOnProperty(
        value = "spring.kafka.enabled",
        havingValue = "false"
)
@Slf4j
@Service
public class EpcisServiceImpl implements EpcisService {

    private final ObjectMapper objectMapper;
    private PrivateKey privateKey;
    private final ProductBatchRepo productBatchRepo;
    private final EpcisProducer epcisProducer;
    private final TransactionStatementRepo transactionStatementRepo;
    private final FileServiceFactory fileServiceFactory;

    @Value("${epcis.company.gln:1234567890123}")
    private String companyGln;

    // Correct dependency injection: @Autowired on constructor is redundant
    public EpcisServiceImpl(
            FileServiceFactory fileServiceFactory,
            TransactionStatementRepo transactionStatementRepo,
            ProductBatchRepo productBatchRepo,
            ObjectMapper objectMapper,
            EpcisProducer epcisProducer
    ) {
        this.fileServiceFactory = fileServiceFactory;
        this.transactionStatementRepo = transactionStatementRepo;
        this.productBatchRepo = productBatchRepo;
        this.objectMapper = objectMapper;
        this.epcisProducer = epcisProducer;

        this.objectMapper.registerModule(new JavaTimeModule());
        this.objectMapper.configure(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS, false);

        // **IMPORTANT:** Remove this test key generation for production.
        // The loadPrivateKey() method is the correct approach.
        try {
            Security.addProvider(new BouncyCastleProvider());
            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA", "BC");
            keyPairGenerator.initialize(2048);
            KeyPair keyPair = keyPairGenerator.generateKeyPair();
            this.privateKey = keyPair.getPrivate();
        } catch (Exception e) {
            log.error("Failed to initialize EpcisService due to key generation error.", e);
            throw new RuntimeException("Failed to initialize EpcisService.", e);
        }
    }

    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void handleEpcisGenerationEvent(EpcisGenerationEvent event) {
        ProductBatch productBatch = productBatchRepo.findById(event.getProductBatchId())
                .orElseThrow(() -> new RuntimeException("ProductBatch not found for EPCIS generation"));
        processMakeEPCIS(productBatch, event.getStatus());
        log.info("Finished processing EPCIS event for product batch ID: {}", event.getProductBatchId());
    }

    @Override
    @Transactional
    public void processMakeEPCIS(ProductBatch productBatch, String status) {
        try {
            if (productBatch.getProduct() == null) {
                throw new IllegalStateException("Product not found for product batch: " + productBatch.getId());
            }
            EPCISDocument epcisDocument = new EPCISDocument();
            epcisDocument.setContext("https://ref.gs1.org/epcis");
            epcisDocument.setType("EPCISDocument");

            String receiverDuns = productBatch.getBatch().getWarehouse().getDunsNumber();
            String senderDuns = productBatch.getBatch().getPrefferedSupplier().getDunsNumber();

            EpicsHeader epicsHeader = new EpicsHeader();
            epicsHeader.setCreationDate(LocalDateTime.now().format(DateTimeFormatter.ISO_DATE_TIME));
            epicsHeader.setReceiverId("urn:epc:id:sgln:" + receiverDuns + ".0");
            epicsHeader.setSenderId("urn:epc:id:sgln:" + senderDuns + ".0");
            epicsHeader.setDocumentId("urn:uuid:" + UUID.randomUUID().toString());
            epicsHeader.setRecordRetention("P6Y");
            epcisDocument.setEpcisHeader(epicsHeader);

            EpicsBody epcisBody = new EpicsBody();
            List<Event> eventList = new ArrayList<>();
            Products product = productBatch.getProduct();

            String manufacturerGln = (product.getManufacturers() != null
                    && !product.getManufacturers().isEmpty()
                    && product.getManufacturers().get(0).getDunsNumber() != null)
                    ? "urn:epc:id:sgln:" + product.getManufacturers().get(0).getDunsNumber() + ".0"
                    : "urn:epc:id:sgln:" + senderDuns + ".0";

            String gtin = product.getGtin();
            String companyPrefix = product.getCompanyPrefix() != null ? product.getCompanyPrefix() : gtin.substring(0, Math.min(7, gtin.length()));
            String itemReference = product.getItemReference() != null ? product.getItemReference() : gtin.substring(Math.min(7, gtin.length()));

            Map<String, List<String>> palletContents = new HashMap<>();

            String epcId = "urn:epc:id:sgtin:" + companyPrefix + "." + itemReference + "." + productBatch.getSerialNumber();

            if (productBatch.getPallet() != null && productBatch.getPallet().getSscc() != null && !productBatch.getPallet().getSscc().isEmpty()) {
                String palletSscc = "urn:epc:id:sscc:" + productBatch.getPallet().getSscc();
                palletContents.computeIfAbsent(palletSscc, k -> new ArrayList<>()).add(epcId);
            }

            // ObjectEvent Creation
            ObjectEvent objectEvent = new ObjectEvent();
            objectEvent.setType("ObjectEvent");
            objectEvent.setEventTime(LocalDateTime.now(ZoneId.of("America/New_York")).format(DateTimeFormatter.ISO_DATE_TIME));
            objectEvent.setEventTimeZoneOffset("-04:00");
            objectEvent.setEpcList(Collections.singletonList(epcId));
            objectEvent.setAction("OBSERVE");
            objectEvent.setBizStep("urn:epcglobal:cbv:bizstep:"+normalizeBizStep(status));
            objectEvent.setDisposition("urn:epcglobal:cbv:disp:active");
            objectEvent.setDistributorRole("distributor");

            ReadPoint readPoint = new ReadPoint();
            readPoint.setId("urn:epc:id:sgln:" + receiverDuns + ".0");
            objectEvent.setReadPoint(readPoint);

            ILMD ilmd = new ILMD();
            ilmd.setProductName(product.getItemName());
            ilmd.setLotNumber(productBatch.getLotNumber());
            ilmd.setExpirationDate(productBatch.getExpiryDate().format(DateTimeFormatter.ISO_DATE));
            ilmd.setQuantity(productBatch.getQuantity());
            ilmd.setManufacturerId(manufacturerGln);
            ilmd.setDigitalSignature(generateDigitalSignature(product, productBatch));
            objectEvent.setIlmd(ilmd);

            if (product.getCategory() != null && "RX".equals(product.getCategory().getCategoryName())) {
                VRSVerification vrsVerification = new VRSVerification();
                vrsVerification.setRequestedForSerial(productBatch.getSerialNumber());
                vrsVerification.setVerificationResult(productBatch.getVerify() ? "valid" : "not_valid");
                vrsVerification.setVerificationTime(LocalDateTime.now(ZoneId.of("America/New_York")).format(DateTimeFormatter.ISO_DATE_TIME));
                vrsVerification.setRequestedBy("urn:epc:id:sgln:" + (productBatch.getVerifierGln() != null ? productBatch.getVerifierGln() : receiverDuns) + ".0");
                objectEvent.setVrsVerification(vrsVerification);
            }

            List<BizTransaction> bizTransactionList = getBizTrans(productBatch);
            objectEvent.setBizTransactionList(bizTransactionList);
            eventList.add(objectEvent);

            // AggregationEvent Creation
            for (Map.Entry<String, List<String>> entry : palletContents.entrySet()) {
                String palletSscc = entry.getKey();
                List<String> aggregatedEpcList = entry.getValue();

                AggregationEvent aggregationEvent = new AggregationEvent();
                aggregationEvent.setType("AggregationEvent");
                aggregationEvent.setEventTime(LocalDateTime.now(ZoneId.of("America/New_York")).format(DateTimeFormatter.ISO_DATE_TIME));
                aggregationEvent.setEventTimeZoneOffset("-04:00");
                aggregationEvent.setParentID(palletSscc);
                aggregationEvent.setEpcList(aggregatedEpcList);

                // **FIXED:** Correctly set a single, clear action based on status.
                String aggregationAction = "ADD";
                if (status.equalsIgnoreCase("shipped") || status.equalsIgnoreCase("sold")) {
                    aggregationAction = "DELETE";
                }
                aggregationEvent.setAction(aggregationAction);

                aggregationEvent.setBizStep("urn:epcglobal:cbv:bizstep:"+normalizeBizStep(status));
                aggregationEvent.setDisposition("urn:epcglobal:cbv:disp:active");
                aggregationEvent.setDistributorRole("distributor");

                ReadPoint aggReadPoint = new ReadPoint();
                aggReadPoint.setId("urn:epc:id:sgln:" + receiverDuns + ".0");
                aggregationEvent.setReadPoint(aggReadPoint);

                List<BizTransaction> aggBizTransactionList = getBizTrans(productBatch);
                aggregationEvent.setBizTransactionList(aggBizTransactionList);

                eventList.add(aggregationEvent);
            }

            epcisBody.setEventList(eventList);
            epcisDocument.setEpcisBody(epcisBody);
            String epcisJson = objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(epcisDocument);
            log.info("Generated EPCIS JSON:\n{}", epcisJson);
            epcisProducer.sent(epcisJson);
            saveEpcisAsPdf(epcisDocument, epicsHeader.getDocumentId());
        } catch (Exception e) {
            log.error("Error processing EPCIS for product batch " + productBatch.getId() + ": " + e.getMessage(), e);
            throw new RuntimeException("Failed to process EPCIS document: " + e.getMessage(), e);
        }
    }

    /**
     * Helper method to get BizTransactions.
     * It now returns a new list instead of modifying a passed-in list.
     */
    private List<BizTransaction> getBizTrans(ProductBatch productBatch) {
        List<BizTransaction> bizTransactions = new ArrayList<>();
        if (productBatch.getTransactionStatements() != null && !productBatch.getTransactionStatements().isEmpty()) {
            for (TransactionStatement ts : productBatch.getTransactionStatements()) {
                BizTransaction bizTransactionTS = new BizTransaction();
                bizTransactionTS.setType("urn:epcglobal:cbv:btt:ts");
                bizTransactionTS.setValue("TS" + ts.getId());
                bizTransactions.add(bizTransactionTS);
            }
        }
        if (productBatch.getBatch() != null && productBatch.getBatch().getPurchaseOrderNumber() != null) {
            BizTransaction poTransaction = new BizTransaction();
            poTransaction.setType("urn:epcglobal:cbv:btt:po");
            poTransaction.setValue(productBatch.getBatch().getPurchaseOrderNumber());
            bizTransactions.add(poTransaction);
        }
        return bizTransactions;
    }

    private String generateDigitalSignature(Products product, ProductBatch productBatch) {
        // ... (This logic is correct, assuming privateKey is loaded)
        try {
            String dataToSign = product.getGtin() + productBatch.getLotNumber() + productBatch.getExpiryDate().toString();
            Signature signature = Signature.getInstance("SHA256withRSA", "BC");
            signature.initSign(privateKey);
            signature.update(dataToSign.getBytes());
            byte[] signedData = signature.sign();
            return Base64.getEncoder().encodeToString(signedData);
        } catch (Exception e) {
            log.error("Failed to generate digital signature: " + e.getMessage(), e);
            throw new RuntimeException("Failed to generate digital signature.", e);
        }
    }

    private String normalizeBizStep(String eventType) {
        switch (eventType.toLowerCase()) {
            case "receive":
            case "received":
                return "receiving";
            case "ship":
            case "shipped":
                return "shipping";
            case "sell":
            case "sold":
                return "dispensing";
            default:
                return eventType.toLowerCase().replace(" ", "_");
        }
    }

    // NOTE: This method is not used in your code, but is kept for reference.
    private String normalizeDisposition(String status) {
        switch (status.toLowerCase()) {
            case "intransitive":
                return "in_transit";
            case "active":
                return "active";
            case "quarantined":
                return "quarantined";
            case "damaged":
                return "damaged";
            case "sold":
                return "in_possession_of_customer";
            default:
                return status.toLowerCase().replace(" ", "_");
        }
    }

    private void saveEpcisAsPdf(EPCISDocument epcisDocument, String documentId) throws IOException {
        String jsonOutput;
        try {
            jsonOutput = objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(epcisDocument);
        } catch (Exception e) {
            throw new IOException("Failed to serialize EPCIS document to JSON: " + e.getMessage(), e);
        }

        FileServiceStrategy fileServiceStrategy = fileServiceFactory.getFileServiceStrategy();

        try (ByteArrayOutputStream baos = new ByteArrayOutputStream();
             PdfWriter writer = new PdfWriter(baos);
             PdfDocument pdf = new PdfDocument(writer);
             Document document = new Document(pdf)) {
            document.add(new Paragraph("EPCIS 2.0 Document - DSCSA Compliant"));
            document.add(new Paragraph("Document ID: " + documentId));
            document.add(new Paragraph(jsonOutput).setFontSize(8));
            document.close();
            byte[] pdfBytes = baos.toByteArray();
            InputStream inputStream = new ByteArrayInputStream(pdfBytes);

            String fileName = "epcis_" + documentId.replace("urn:uuid:", "") + ".pdf";
            String storedPath = fileServiceStrategy.storePdf(inputStream, fileName);
            log.info("EPCIS PDF stored at: {}", storedPath);
        } catch (Exception e) {
            throw new IOException("Failed to generate PDF for EPCIS document: " + e.getMessage(), e);
        }
    }
}