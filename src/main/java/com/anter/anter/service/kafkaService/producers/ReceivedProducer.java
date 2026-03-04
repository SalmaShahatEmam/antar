package com.anter.anter.service.kafkaService.producers;

import com.anter.anter.dto.products.productEventDto.ProductRecievedEvent;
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
public class ReceivedProducer {
    private final KafkaTemplate<String, Object> kafka;
    @Value("${kafka.topic.received}")
    private String topic;

    @Autowired
    public ReceivedProducer(KafkaTemplate<String, Object> kafka) {
        this.kafka = kafka;
    }

    public void send(ProductRecievedEvent receivedEvent) {
        try {
            kafka.send(topic, receivedEvent).get();
        } catch (Exception e) {
            throw new RuntimeException("Failed to send Kafka message: " + e.getMessage(), e);
        }
    }
}

