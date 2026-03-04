package com.anter.anter.service.searchService.impl;

import com.anter.anter.dto.products.ProductsDto;
import com.anter.anter.dto.response.CustomPageResponse;
import com.anter.anter.mapper.ProductMapper;
import com.anter.anter.model.products.Products;
import com.anter.anter.model.elasicEntites.ProductDocument;
import com.anter.anter.model.elasicEntites.ProductFilter;
import com.anter.anter.jpaRepo.ProductsRepo;
import com.anter.anter.elasticService.elasticServiceCustom;
import com.anter.anter.service.roleService.strategyProduct.ProductRoleService;
import com.anter.anter.service.searchService.SearchService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class SearchServiceImpl implements SearchService {
    //@Autowired
//    private ProductElasticRepo productElasticRepo;
    @Autowired
    private ProductsRepo productsRepo;
    @Autowired
    private ProductMapper productMapper;
    @Autowired
    private ProductRoleService productRoleService;
    @Autowired
    private RedisTemplate redisTemplate;
    @Autowired
    private elasticServiceCustom productRepositoryCustom;


    @Override
    public CustomPageResponse<ProductsDto> searchProducts(String keyword, String role, int productSize, int pageNumber) {
        try {
            String key = String.format("products::%s::%s::%d::%d", keyword, role, pageNumber, productSize);

            Object cached = redisTemplate.opsForValue().get(key);

            if (cached != null && cached instanceof List) {
                @SuppressWarnings("unchecked") List<ProductsDto> products = (List<ProductsDto>) cached;

                Page<ProductsDto> productsDtoPage = new PageImpl<>(products, PageRequest.of(pageNumber, productSize), products.size());
                CustomPageResponse<ProductsDto> response = new CustomPageResponse<>(productsDtoPage);
                return response;
            }

            List<ProductDocument> documents = productRepositoryCustom.autocompleteSearch(keyword);
            if (documents.isEmpty()) throw new RuntimeException("No item found");
            List<Long> ids = documents.stream().map(ProductDocument::getId).collect(Collectors.toList());

            int fromIndex = pageNumber * productSize;
            int toIndex = Math.min(fromIndex + productSize, ids.size());

            if (fromIndex >= ids.size()) {
                return new CustomPageResponse<>(Page.empty());
            }

            List<Long> paginatedIds = ids.subList(fromIndex, toIndex);

            List<Products> products = productsRepo.findAllById(paginatedIds);
            List<Products> filteredProducts = productRoleService.filter(role, products);

            Map<Long, Products> productMap = filteredProducts.stream()
                    .collect(Collectors.toMap(Products::getId, Function.identity()));

            List<Products> sortedProducts = paginatedIds.stream().map(productMap::get).filter(Objects::nonNull).toList();

            List<ProductsDto> dtos = sortedProducts.stream().map(productMapper::toDtoOnly).collect(Collectors.toList());

            Page<ProductsDto> productsDtoPage = new PageImpl<>(dtos, PageRequest.of(pageNumber, productSize), ids.size());
            CustomPageResponse<ProductsDto> response = new CustomPageResponse<>(productsDtoPage);

            redisTemplate.opsForValue().set(key, response, Duration.ofMinutes(10));

            return response;

        } catch (Exception e) {
            throw new RuntimeException("No item found", e.getCause());
        }
    }

    @Override
    public List<ProductsDto> filterProducts(List<String> subCategory, List<String> dosage,Boolean inStockOnly) {

        try{
       List<ProductFilter> productFilters = productRepositoryCustom.productFilters(subCategory,dosage,inStockOnly);
            if (productFilters.isEmpty()) {
                return List.of();
            }
       List<Long> ids = productFilters.stream().map(ProductFilter::getId).toList();
       List<Products> products = productsRepo.findAllById(ids);
       return products.stream().map(productMapper::toDtoOnly).toList();

        }catch (Exception e){
                throw new RuntimeException("Error filter",e);
        }
    }

}
