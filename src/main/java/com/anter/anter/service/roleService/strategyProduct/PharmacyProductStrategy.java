package com.anter.anter.service.roleService.strategyProduct;

import com.anter.anter.model.products.Products;
import org.springframework.stereotype.Component;

import java.util.List;
@Component("PHARMACY")
public class PharmacyProductStrategy implements CustomProductFilterStrategy,CustomFilterOnlyProductStrategy {
    @Override
    public List<Products> filter(List<Products> products) {
        return products;
    }

    @Override
    public Products filterProduct(Products products) {
        return products;
    }
}
