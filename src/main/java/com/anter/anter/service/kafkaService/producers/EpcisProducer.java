package com.anter.anter.service.kafkaService.producers;

import com.anter.anter.dto.epcis.EPCISDocument;
import com.anter.anter.model.products.ProductBatch;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
@ConditionalOnProperty(
        value = "spring.kafka.enabled",
        havingValue = "false"
)
@Service
public class EpcisProducer {

    private final KafkaTemplate<String, Object> kafka;
    @Value("${kafka.topic.epcis}")
    private String topic;
    public EpcisProducer(KafkaTemplate<String,Object> kafka){
        this.kafka=kafka;
    }
    public void sent(String epcisDocumentJson){
        try {
            kafka.send(topic, epcisDocumentJson).get();
        } catch (Exception e) {
            throw new RuntimeException("Kafka send failed: " + e.getMessage(), e);
        }
    }
}
