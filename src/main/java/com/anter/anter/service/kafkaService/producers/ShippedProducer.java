package com.anter.anter.service.kafkaService.producers;

import com.anter.anter.dto.products.InventoryTransactionsDto;
import com.anter.anter.dto.products.productEventDto.ProductShippedEvent;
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
public class ShippedProducer {
    private final KafkaTemplate<String, Object> kafka;
    @Value("${kafka.topic.shipped}")
    private String topic;

    @Autowired
    public ShippedProducer(KafkaTemplate<String, Object> kafka) {
        this.kafka = kafka;
    }

    public void send(ProductShippedEvent ev) {
        kafka.send(topic, ev);
    }
}
