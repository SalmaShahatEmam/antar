package com.anter.anter.service.kafkaService.producers;

import com.anter.anter.dto.products.productEventDto.ProductVrsDto;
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
public class VrsProducer {
    private final KafkaTemplate<String, Object> kafkaTemplate;
    @Value("${kafka.topic.vrs}")
    private String topic;

    @Autowired
    public VrsProducer(KafkaTemplate<String, Object> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void send(ProductVrsDto productVrs) {
        try {
            kafkaTemplate.send(topic, productVrs).get();
        } catch (Exception e) {
            throw new RuntimeException("Kafka send failed: " + e.getMessage(), e);

        }
    }

}
