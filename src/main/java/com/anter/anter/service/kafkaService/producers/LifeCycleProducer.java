package com.anter.anter.service.kafkaService.producers;

import com.anter.anter.dto.products.productEventDto.ProductLifeCycleEventDto;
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
public class LifeCycleProducer {
private KafkaTemplate<String,Object> kafka;
@Value("${kafka.topic.lifecycle}")
    private String topic;

@Autowired
   public LifeCycleProducer(KafkaTemplate<String,Object> kafka){
    this.kafka=kafka;
}
public void send(ProductLifeCycleEventDto productLifeCycleEventDto){
    kafka.send(topic,productLifeCycleEventDto);
}

}
