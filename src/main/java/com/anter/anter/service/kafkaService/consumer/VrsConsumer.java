package com.anter.anter.service.kafkaService.consumer;

import com.anter.anter.dto.products.productEventDto.ProductVrsDto;
import com.anter.anter.service.productVrsService.event.ProductVrsEventService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@ConditionalOnProperty(
        value = "spring.kafka.enabled",
        havingValue = "false"
)
@Component
public class VrsConsumer {
    @Autowired
    private ProductVrsEventService productVrsEventService;
    @KafkaListener(topics = "${kafka.topic.vrs}", groupId = "vrs-group")
    public void VerifyProduct(ProductVrsDto vrsDto){
        try{
        productVrsEventService.verifyProductService(vrsDto);
    }catch (Exception e){
        throw e;
        }
    }

}
