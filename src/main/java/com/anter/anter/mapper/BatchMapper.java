package com.anter.anter.mapper;

import com.anter.anter.dto.products.BatchDto;
import com.anter.anter.model.products.Batch;
import org.mapstruct.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import java.util.*;

@Mapper(componentModel = "spring", uses = {ProductTraceabilityMapper.class, WarehouseMapper.class, SupplierMapper.class})
public abstract class BatchMapper {

    @Lazy
    @Autowired
    protected ProductBatchMapper productBatchMapper;

    @Named("toBatchDto")
    @Mapping(target = "warehouseId", source = "warehouse.id")
    @Mapping(target = "prefferedSupplierId",source = "prefferedSupplier.id")
    @Mapping(target = "productBatches", ignore = true)
    public abstract BatchDto toDto(Batch batch);

    @Named("toBatchDtoOnly")
    @Mapping(target = "warehouseId", ignore = true)
    @Mapping(target = "prefferedSupplierId", ignore = true)
    @Mapping(target = "productBatches", expression = "java(productBatchMapper.toListProductBatchesDtoIgnore(batch.getProductBatches()))")
    public abstract BatchDto toDtoOnly(Batch batch);

    @Named("toBatchOnly")
    @Mapping(target = "warehouse", ignore = true)
    @Mapping(target = "prefferedSupplier", ignore = true)
    @Mapping(target = "productBatches", expression = "java(productBatchMapper.toListProductBatchesIgnore(batch.getProductBatches()))")
    public abstract Batch toBatchOnly(BatchDto batch);

    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "updatedBy", ignore = true)
    @Mapping(source = "warehouseId", target = "warehouse.id")
    @Mapping(source = "prefferedSupplierId",target = "prefferedSupplier.id")
    @Mapping(target ="productBatches",ignore = true )
    @Named("toCore")
    public abstract Batch toCore(BatchDto dto);
    @Named("toListBatchDto")
    @IterableMapping(qualifiedByName = "toBatchDto")
 public abstract   List<BatchDto> toListBatchDto(List<Batch> batches);
}
