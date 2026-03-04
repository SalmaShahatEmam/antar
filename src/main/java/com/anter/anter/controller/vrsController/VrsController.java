package com.anter.anter.controller.vrsController;

import com.anter.anter.service.kafkaService.producers.VrsProducer;
import com.anter.anter.service.productVrsService.ProductVrsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;
@ConditionalOnProperty(
        value = "spring.kafka.enabled",
        havingValue = "false"
)
@RequestMapping("/vrs")
@RestController
public class VrsController {
@Autowired
    private ProductVrsService productVrsService;

@PostMapping("/verify/{id}")
    public Mono<ResponseEntity<String>> verifyRx(@PathVariable Long id){
    productVrsService.verifyRxProduct(id);
   return Mono.just(ResponseEntity.accepted().body("Verification request sent to Kafka."));
}

}
