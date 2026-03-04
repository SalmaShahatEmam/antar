package com.anter.anter.service.productPatchService.impl;

import com.anter.anter.dto.products.ProductBatchesDto;
import com.anter.anter.mapper.ProductBatchMapper;
import com.anter.anter.model.products.Batch;
import com.anter.anter.model.products.ProductBatch;
import com.anter.anter.jpaRepo.ProductBatchRepo;
import com.anter.anter.jpaRepo.ProductsRepo;
import com.anter.anter.service.batchService.BatchService;
import com.anter.anter.service.productPatchService.ProductBatchService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
@ConditionalOnProperty(
        value = "spring.kafka.enabled",
        havingValue = "false"
)
@Service
public class ProductBatchScerviceImpl implements ProductBatchService {
    private ProductBatchRepo productBatchRepo;
    private ProductsRepo productsRepo;
    private BatchService batchService;
    private ProductBatchMapper productBatchMapper;

    @Autowired
    ProductBatchScerviceImpl(ProductBatchMapper productBatchMapper,
                             ProductsRepo productsRepo,
                             ProductBatchRepo productBatchRepo, BatchService batchService) {
        this.productBatchRepo = productBatchRepo;
        this.productsRepo = productsRepo;
        this.batchService = batchService;
        this.productBatchMapper = productBatchMapper;
    }
@Transactional
    @Override
    public void createProductBatch(List<ProductBatchesDto> productBatchesDtos, Batch batch) {
        try {

            for (ProductBatchesDto productBatchesDto:productBatchesDtos){
            ProductBatch productBatch = productBatchMapper.toCore(productBatchesDto);
            if (batch != null) {
                productBatch.setBatch(batch);
                productBatchRepo.save(productBatch);
            }
            }
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }
}
