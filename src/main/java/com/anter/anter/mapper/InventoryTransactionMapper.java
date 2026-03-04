package com.anter.anter.mapper;

import com.anter.anter.dto.products.InventoryTransactionsDto;
import com.anter.anter.model.products.InventoryTransaction;
import org.mapstruct.IterableMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.util.*;
@Mapper(componentModel = "spring" ,uses = {
        ProductLightMapper.class, BatchMapper.class
})
public interface InventoryTransactionMapper {
    @Named("ToInvDto")
    @Mapping(target = "productBatchId",source = "productBatch.id")
    InventoryTransactionsDto toDto(InventoryTransaction tx);
    @Named("ToInvListDto")
    @IterableMapping(qualifiedByName = "ToInvDto")
    List<InventoryTransactionsDto> toListDto(List<InventoryTransaction> tx);
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "updatedBy", ignore = true)
    @Mapping(source = "productBatchId",target = "productBatch.id")
    InventoryTransaction toEntity(InventoryTransactionsDto dto);
}