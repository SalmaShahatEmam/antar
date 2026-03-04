package com.anter.anter.mapper;

import com.anter.anter.dto.products.ProductsDto;
import com.anter.anter.model.products.Products;
import org.mapstruct.IterableMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import java.util.*;
@Mapper(componentModel = "spring")
public interface ProductLightMapper {
    @Named("toDtoOnlyList")
    @IterableMapping(qualifiedByName = "toDtoOnly")
    List<ProductsDto> toDtoOnlyList(List<Products> productList);

    @Named("toDtoOnly")
    @Mapping(target = "category", ignore = true)
    @Mapping(target = "productPhoto", ignore = true)
    @Mapping(target = "subCategories", ignore = true)
    @Mapping(target = "manufacturers", ignore = true)
    @Mapping(target = "dosage", ignore = true)
    @Mapping(target = "productBatches", ignore = true)
    @Mapping(target = "saleOrderItems", ignore = true)
    ProductsDto toDtoOnly(Products product);
}
