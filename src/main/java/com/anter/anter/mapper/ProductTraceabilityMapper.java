package com.anter.anter.mapper;

import com.anter.anter.dto.products.productEventDto.ProductRecievedEvent;
import com.anter.anter.dto.products.productEventDto.ProductShippedEvent;
import com.anter.anter.dto.products.productEventDto.ProductTraceabilityDto;
import com.anter.anter.model.products.ProductTraceability;
import org.mapstruct.IterableMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.util.*;
@Mapper(componentModel = "spring",uses = ProductLightMapper.class)
public interface ProductTraceabilityMapper {
    @Named("toProductsDto")

    ProductTraceabilityDto toDto(ProductTraceability trace);
    @Named("toListProductDto")
    @IterableMapping(qualifiedByName = "toProductsDto")
    List<ProductTraceabilityDto> toListDto(List<ProductTraceability> trace);
    @Named("toListProductTraceIgnore")
    @IterableMapping(qualifiedByName = "toCore")
    List<ProductTraceability> toList(List<ProductTraceabilityDto> trace);
    @Named("toCore")
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "updatedBy", ignore = true)
    ProductTraceability toCore(ProductTraceabilityDto dto);


    @IterableMapping(qualifiedByName = "toCore")
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "productBatch", ignore = true)
    @Mapping(target = "ndcCode", ignore = true)
    ProductTraceability toProductTraceability(ProductShippedEvent event);

    @IterableMapping(qualifiedByName = "toCore")
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "productBatch", ignore = true)
    ProductTraceability toProductTraceability(ProductRecievedEvent event);
}