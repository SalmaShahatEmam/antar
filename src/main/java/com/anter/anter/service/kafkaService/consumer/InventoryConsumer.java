package com.anter.anter.service.kafkaService.consumer;

import com.anter.anter.dto.epcis.EPCISDocument;
import com.anter.anter.dto.products.InventoryTransactionsDto;
import com.anter.anter.dto.products.productEventDto.ProductLifeCycleEventDto;
import com.anter.anter.dto.products.productEventDto.ProductRecievedEvent;
import com.anter.anter.dto.products.productEventDto.ProductShippedEvent;

import com.anter.anter.model.products.ProductBatch;
import com.anter.anter.service.epcisService.EpcisService;
import com.anter.anter.service.inventoryService.InventoryService;
import com.anter.anter.service.productLifeCycleService.ProductLifeCycleService;
import com.anter.anter.service.productRecievedService.ProductReceivedService;
import com.anter.anter.service.productShippedService.ProductShippedService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

@ConditionalOnProperty(
        value = "spring.kafka.enabled",
        havingValue = "false"
)
@Component
public class InventoryConsumer {
    @Autowired
    private InventoryService svc;
    @Autowired
    private ProductShippedService productShippedService;
    @Autowired
    private ProductReceivedService productReceivedService;
    @Autowired
    private ProductLifeCycleService productLifeCycleService;
    @Autowired
    private EpcisService epcisService;


    @KafkaListener(topics = "${kafka.topic.inventory}", groupId = "inventory-group")
    public void onEvent(InventoryTransactionsDto ev) {
        svc.processEvent(ev);
    }

    @KafkaListener(topics = "${kafka.topic.inventory}.DLT")
    public void onDlq(Object msg) {
        // سجل، أو أرسل تنبيه
        System.err.println("DLQ received: " + msg);
    }

    @KafkaListener(topics = "${kafka.topic.shipped}", groupId = "shipping-group")
    public void listenProductShippedEvents(ProductShippedEvent event) {
        System.out.println("Received Product Shipped Event for ProductBatch ID: " + event.getProductBatchId());
        try {
            productShippedService.processShippedEvent(event);
        } catch (Exception e) {
            System.err.println("Error processing shipped event: " + e.getMessage());
            throw e;
        }
    }
    @KafkaListener(topics = "${kafka.topic.received}", groupId = "receiving-group")
    public void listenProductReceivedEvents(ProductRecievedEvent event) {
        System.out.println("Received Product Received Event for ProductBatch ID: " + event.getProductBatchId());
        try {
            productReceivedService.processReceivedEvent(event);
        } catch (Exception e) {
            System.err.println("Error processing received event: " + e.getMessage());
            throw e;
        }
    }

    @KafkaListener(topics = "${kafka.topic.lifecycle}", groupId = "lifecycle-group")
    public void listenProductLifecycleEvents(ProductLifeCycleEventDto event) {
        System.out.println("Received Lifecycle Event: " + event.getEventType() + " for ProductBatch ID: " + event.getProductBatchId());
        try {
            productLifeCycleService.processLifecycleEvent(event);
        } catch (Exception e) {
            System.err.println("Error processing lifecycle event: " + e.getMessage());
            throw e;
        }
    }

    @KafkaListener(topics = "${kafka.topic.epcis}", groupId = "epcis-document-group",
            containerFactory = "kafkaListenerContainerFactory")
    public void listenEpcisDocuments(String epcisDocumentJson) {
        try {
            System.out.println("Received EPCIS Document JSON: ");

            // 1. (اختياري) لو عايز تحول الـ JSON String لـ EPCISDocument Object تاني للتحقق أو المعالجة
            // EPCISDocument epcisDocument = objectMapper.readValue(epcisDocumentJson, EPCISDocument.class);
            // System.out.println("Parsed EPCIS Document ID: " + epcisDocument.getEpcisHeader().getDocumentId());

            // 2. (أساسي) حفظ الـ EPCIS Document في قاعدة بيانات أو نظام تخزين
            // لو عندك EPCIS Repository، هتحفظه هنا
            // مثلاً: epcisDocumentRepository.save(epcisDocument);
            // أو لو هتحفظ الـ JSON String مباشرة: epcisDocumentRepository.saveJson(epcisDocumentJson);

            // 3. (مهم جداً لـ DSCSA Compliance) إعادة إرسال الـ EPCIS Document لشركاء العمل
            // هنا بيتم اللوجيك بتاع إرسال الـ EPCIS XML/JSON لجهة تانية (المصنع، الموزع، الصيدلية التالية في السلسلة)
            // ده ممكن يكون عن طريق:
            // - HTTP POST / REST API Call لـ endpoint بتاع شريك العمل
            // - SFTP
            // - AS2 (يتطلب مكتبات أو حلول متخصصة)
            // - E-mail (أقل شيوعاً للاستخدام الآلي)
            // sendToTradingPartner(epcisDocumentJson);

        } catch (Exception e) {
            System.err.println("Error processing received EPCIS Document from Kafka: " + e.getMessage());
            e.printStackTrace();
            throw e;
            // هنا ممكن تعمل logging للخطأ أو تبعت تنبيه
            // أو ترجع الـ message لـ Kafka تاني لو الـ container factory متظبط لـ retry
        }
    }

    // مثال على دالة لإرسال لـ Trading Partner (هتحتاج تكملها حسب الـ API بتاعهم)
    // private void sendToTradingPartner(String epcisDocumentJson) {
    //     try {
    //         // مثال بسيط باستخدام RestTemplate
    //         // RestTemplate restTemplate = new RestTemplate();
    //         // String partnerUrl = "https://partner.example.com/epcis-endpoint"; // ده لازم يجي من الـ config أو DB
    //         // HttpHeaders headers = new HttpHeaders();
    //         // headers.setContentType(MediaType.APPLICATION_JSON);
    //         // HttpEntity<String> request = new HttpEntity<>(epcisDocumentJson, headers);
    //         // ResponseEntity<String> response = restTemplate.postForEntity(partnerUrl, request, String.class);
    //         // if (response.getStatusCode().is2xxSuccessful()) {
    //         //     System.out.println("Successfully sent EPCIS Document to trading partner.");
    //         // } else {
    //         //     System.err.println("Failed to send EPCIS Document to trading partner: " + response.getStatusCode());
    //         // }
    //     } catch (Exception e) {
    //         System.err.println("Error sending EPCIS Document to trading partner: " + e.getMessage());
    //         e.printStackTrace();
    //         // ممكن ترمي Exception هنا عشان الـ Kafka listener يعمل retry
    //     }
    // }
}

