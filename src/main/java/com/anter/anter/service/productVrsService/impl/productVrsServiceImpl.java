package com.anter.anter.service.productVrsService.impl;

import com.anter.anter.dto.products.productEventDto.ProductVrsDto;
import com.anter.anter.dto.user.messageModel.MessageToAll;
import com.anter.anter.model.products.ProductBatch;
import com.anter.anter.model.products.ProductTraceability;
import com.anter.anter.jpaRepo.ProductBatchRepo;
import com.anter.anter.jpaRepo.ProductTraceabilityRepo;
import java.util.*;
import com.anter.anter.service.kafkaService.producers.VrsProducer;
import com.anter.anter.service.productVrsService.ProductVrsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@ConditionalOnProperty(
        value = "spring.kafka.enabled",
        havingValue = "false"
)
@Service
public class productVrsServiceImpl implements ProductVrsService {
    @Autowired
    private ProductBatchRepo productBatchRepo;
    @Autowired
    private ProductTraceabilityRepo productTraceabilityRepo;
    @Autowired
    private VrsProducer vrsProducer;
    @Transactional
    @Override
    public MessageToAll verifyRxProduct(Long productId) {
       Optional<ProductBatch> batch = productBatchRepo.findTopByProduct_IdOrderByCreatedAtAsc(productId);

        if (batch.isEmpty()) {
            throw new RuntimeException("No product batches found for product ID: " + productId);
        }


            List<ProductTraceability> traceabilities = productTraceabilityRepo
                    .findAllByProductBatch(batch.get());

            if (traceabilities.isEmpty()) {
                throw new RuntimeException("No traceability found for batch: " + batch.get().getId());
            }

           ProductTraceability trace = traceabilities.get(0);
                ProductVrsDto dto = new ProductVrsDto();
                dto.setLotNumber(batch.get().getLotNumber());
                dto.setGtin(batch.get().getProduct().getGtin());
                dto.setSerialNumber(trace.getSerialNumber());
                dto.setExpirationDate(String.valueOf(batch.get().getExpiryDate()));
                vrsProducer.send(dto);


        return new MessageToAll<>("Verified all medicines for product ID: " + productId);
    }

}
