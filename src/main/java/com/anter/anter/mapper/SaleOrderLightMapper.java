package com.anter.anter.mapper;

import com.anter.anter.dto.order.SalesOrderDto;
import com.anter.anter.model.order.SalesOrder;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

@Mapper(componentModel = "spring")
public interface SaleOrderLightMapper {
//    @Named("toSalesOrderDto")
//    @Mapping(target = "accountId",source = "account.accountId")
//    @Mapping(target = "accountName",source = "account.businessName")
//    @Mapping(target = "items" ,ignore = true)
//    @Mapping(target = "invoice" ,ignore = true)
//    @Mapping(target = "payment" ,ignore = true)
//    @Mapping(target = "addressName" ,ignore = true)
//    SalesOrderDto toSalesOrderDto(SalesOrder order);
}