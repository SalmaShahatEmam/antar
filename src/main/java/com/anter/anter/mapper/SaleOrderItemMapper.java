package com.anter.anter.mapper;

import com.anter.anter.dto.order.SalesOrderItemDto;
import com.anter.anter.model.order.SaleOrderItem;
import org.mapstruct.IterableMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.util.*;
@Mapper(componentModel = "spring",uses = {SaleOrderLightMapper.class,ProductBatchMapper.class})
public interface SaleOrderItemMapper {
//    @Named("toSalesOrderDto")
//    @Mapping(target = "salesOrder",source = "salesOrder",qualifiedByName = "toSalesOrderDto")
//    SalesOrderItemDto toDto(SaleOrderItem item);
//    @Named("toListSalesOrderDto")
//    @IterableMapping(qualifiedByName = "toSalesOrderDto")
//    List<SalesOrderItemDto> toListDto(List<SaleOrderItem> item);
//    @Mapping(target = "createdAt", ignore = true)
//    @Mapping(target = "createdBy", ignore = true)
//    @Mapping(target = "updatedAt", ignore = true)
//    @Mapping(target = "updatedBy", ignore = true)
//    SaleOrderItem toEntity(SalesOrderItemDto dto);
@Mapping(source = "productBatch", target = "productBatch",qualifiedByName = "toProductBatchDto")
SalesOrderItemDto toDto(SaleOrderItem saleOrderItem);

    @Mapping(target = "salesOrder", ignore = true)
            @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "updatedBy", ignore = true)
    SaleOrderItem toEntity(SalesOrderItemDto saleOrderItemDto);

}