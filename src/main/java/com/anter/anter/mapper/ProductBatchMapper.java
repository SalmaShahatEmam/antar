package com.anter.anter.mapper;

import com.anter.anter.dto.order.CartItemDto;
import com.anter.anter.dto.products.ProductBatchesDto;
import com.anter.anter.model.products.ProductBatch;
import org.mapstruct.*;
import org.mapstruct.factory.Mappers;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Mapper(componentModel = "spring", uses = {ProductLightMapper.class, BatchMapper.class})
public abstract class ProductBatchMapper {

    @Lazy
    @Autowired
    protected BatchMapper batchMapper;
    static ProductBatchMapper INSTANCEBatch = Mappers.getMapper(ProductBatchMapper.class);

    @Named("toProductBatchDto")
    @Mapping(target = "productId", ignore = true)
    @Mapping(target = "inventoryTransactions", ignore = true)
    @Mapping(target = "batch", expression = "java(batchMapper.toDto(pb.getBatch()))")
    public abstract ProductBatchesDto toDto(ProductBatch pb);

    @Named("toProductBatchDtoIgnore")
    @Mapping(target = "productId", ignore = true)
    @Mapping(target = "inventoryTransactions", ignore = true)
    @Mapping(target = "batch", ignore = true)
    public abstract ProductBatchesDto toDtoIgrnore(ProductBatch pb);

    @Named("toListProductBatchesDto")
    @IterableMapping(qualifiedByName = "toProductBatchDto")
    public abstract List<ProductBatchesDto> toListProductBatchesDto(List<ProductBatch> pb);

    @Named("toListProductBatchesDtoIgnore")
    @IterableMapping(qualifiedByName = "toProductBatchDtoIgnore")
    public abstract List<ProductBatchesDto> toListProductBatchesDtoIgnore(List<ProductBatch> pb);

    @Named("toCoreOnly")
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "updatedBy", ignore = true)
    @Mapping(target = "product.id", source = "productId")
    @Mapping(target = "inventoryTransactions", ignore = true)
    @Mapping(target = "batch.id", ignore = true)
    @Mapping(target = "pallet",ignore = true)
    public abstract ProductBatch toCore(ProductBatchesDto dto);

    @Named("toListProductBatchesIgnore")
    @IterableMapping(qualifiedByName = "toCoreOnly")
    public abstract List<ProductBatch> toListProductBatchesIgnore(List<ProductBatchesDto> pb);


    @Mapping(target = "productBatchSerialNumber", source = "serialNumber")
    @Mapping(target = "productBatchLotNumber", source = "lotNumber")
    @Mapping(target = "productBatchExpiryDate", source = "expiryDate")
   public abstract  void  updateCartItemDtoFromProductBatch(ProductBatch productBatch, @MappingTarget CartItemDto cartItemDto); // (PBM1)

}
