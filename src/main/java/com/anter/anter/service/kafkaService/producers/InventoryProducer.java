package com.anter.anter.service.kafkaService.producers;

import com.anter.anter.dto.products.InventoryTransactionsDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
@ConditionalOnProperty(
        value = "spring.kafka.enabled",
        havingValue = "false"
)
@Service
public class InventoryProducer {
    private final KafkaTemplate<String, Object> kafka;
    @Value("${kafka.topic.inventory}")
    private String topic;
    @Autowired
    public InventoryProducer(KafkaTemplate<String, Object> kafka) {
        this.kafka = kafka;
    }

    public void send(InventoryTransactionsDto ev) {
        try {
            kafka.send(topic, ev).get();
        } catch (Exception e) {
            throw new RuntimeException("Kafka send failed: " + e.getMessage(), e);
        }
    }
}
