package com.anter.anter.service.roleService.strategyProduct;

import com.anter.anter.model.products.Products;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component("RETAIL_STORE")
public class RetailStoriesProductStrategy implements CustomProductFilterStrategy,CustomFilterOnlyProductStrategy {
    @Override
    public List<Products> filter(List<Products> products) {

       List<Products> productsList =  products.stream().filter(products1 -> {
           System.out.println(products1.getCategory().getCategoryName());
           return products1.getCategory().getCategoryName().equals("OTC")
                || products1.getCategory().getCategoryName().equals("Personal Care");

       }).collect(Collectors.toList());
    return productsList;
    }

    @Override
    public Products filterProduct(Products products) {
        if(   products.getCategory().getCategoryName().equals("OTC")
                || products.getCategory().getCategoryName().equals("Personal Care")){
          return products;
        }
       throw new RuntimeException("Don\'t find product");
    }
}
