package com.anter.anter.service.productVrsService.event.impl;

import com.anter.anter.dto.products.productEventDto.ProductVrsDto;
import com.anter.anter.dto.user.messageModel.MessageToAll;
import com.anter.anter.model.products.ProductTraceability;
import com.anter.anter.jpaRepo.ProductTraceabilityRepo;
import com.anter.anter.service.productVrsService.event.ProductVrsEventService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
@ConditionalOnProperty(
        value = "spring.kafka.enabled",
        havingValue = "false"
)
@Service
@Slf4j
public class ProductVrsEventServiceImpl implements ProductVrsEventService {
   @Autowired
   private RestTemplate restTemplate;
   @Value("${spring.data.rest.base-path}")
   private String baseUrl;
    @Value("${spring.data.rest.headers.api-key}")
    private String apiKey;
    @Value("${spring.data.rest.headers.client-id}")
    private String clientId;

    @Autowired
    private ProductTraceabilityRepo productTraceabilityRepo;
    @Override
    public void verifyProductService(ProductVrsDto vrsDto)  {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("api-key", apiKey);
        headers.set("client-id", clientId);
        HttpEntity<ProductVrsDto> httpEntity = new HttpEntity<>(vrsDto,headers);
        try {
            ResponseEntity<MessageToAll> response = restTemplate.postForEntity(baseUrl, httpEntity, MessageToAll.class);
            if (response.getStatusCode().is2xxSuccessful()) {
            ProductTraceability productTraceability =  productTraceabilityRepo.findBySerialNumber(vrsDto.getSerialNumber());
              productTraceability.setVerify(true);
              productTraceabilityRepo.save(productTraceability);
                log.info("✅ VRS verified successfully for serial: {}", vrsDto.getSerialNumber());
            } else {
                log.warn("⚠️ VRS service returned non-200 status: {}", response.getStatusCode());
                throw new RuntimeException("VRS API failed");
            }
        } catch (Exception e) {
            log.error("❌ Error calling VRS service for serial {}: {}", vrsDto.getSerialNumber(), e.getMessage());
            throw e;
        }
    }
}
