package com.anter.anter.mapper;

import com.anter.anter.dto.order.SalesOrderDto;
import com.anter.anter.model.order.SalesOrder;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

@Mapper(componentModel = "spring", uses = { SaleOrderItemMapper.class, ShipmentMapper.class })
public interface SaleOrderMapper {
    @Named("toSalesOrderDto")
    @Mapping(target = "accountId",source = "account.accountId")
    @Mapping(target = "items" ,ignore = true)
    @Mapping(target = "invoice" ,ignore = true)
    @Mapping(target = "payment" ,ignore = true)
    @Mapping(source = "shipment",target = "shipment",qualifiedByName = "toListShipmentDto")
    SalesOrderDto toDto(SalesOrder order);
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "updatedBy", ignore = true)
    @Mapping(target = "account", ignore = true)
    @Mapping(target = "items", ignore = true)
    @Mapping(target = "shipment", ignore = true)
    @Mapping(target = "invoice", ignore = true)
    @Mapping(target = "payment", ignore = true)
    SalesOrder toEntity(SalesOrderDto dto);

}