package com.anter.anter.mapper;

import com.anter.anter.dto.products.productEventDto.ProductRecievedEvent;
import com.anter.anter.dto.products.productEventDto.ProductShippedEvent;
import com.anter.anter.model.products.TransactionStatement;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring",uses = ProductTraceabilityMapper.class)
public interface TransactionStatementMapper {
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "updatedBy", ignore = true)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "productBatch", ignore = true)
    @Mapping(source = "shipmentDate", target = "shipmentDate")
    @Mapping(target = "legalPossession", constant = "true")
    @Mapping(target = "authorizedTradingPartner", constant = "true")
    @Mapping(target = "receivedUnderDSCSA", constant = "true")
    @Mapping(target = "comment", expression = "java(\"Shipped from \" + event.getFromDuns() + \" to \" + event.getToDuns())")
    TransactionStatement toTransactionStatement(ProductShippedEvent event);
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "updatedBy", ignore = true)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "productBatch", ignore = true)
    @Mapping(source = "receivedDate", target = "shipmentDate") // تاريخ الاستلام هو تاريخ الشحنة في TS
    TransactionStatement toTransactionStatement(ProductRecievedEvent event);
}
