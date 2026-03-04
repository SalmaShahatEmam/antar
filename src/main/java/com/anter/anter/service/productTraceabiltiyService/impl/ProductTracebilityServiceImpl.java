package com.anter.anter.service.productTraceabiltiyService.impl;

import com.anter.anter.mapper.ProductTraceabilityMapper;
import com.anter.anter.jpaRepo.ProductTraceabilityRepo;
import com.anter.anter.jpaRepo.ProductsRepo;
import com.anter.anter.service.productTraceabiltiyService.ProductTraceabilityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProductTracebilityServiceImpl implements ProductTraceabilityService {

    @Autowired
    private ProductTraceabilityMapper productTraceabilityMapper;
    @Autowired
    private ProductTraceabilityRepo productTraceabilityRepo;
    @Autowired
    private ProductsRepo productsRepo;
}
