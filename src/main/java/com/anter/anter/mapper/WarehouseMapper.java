package com.anter.anter.mapper;

import com.anter.anter.dto.products.WarehouseDto;
import com.anter.anter.model.products.Warehouse;
import org.mapstruct.IterableMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import java.util.*;
@Mapper(componentModel = "spring",uses = {BatchMapper.class,ProductLightMapper.class})
public interface WarehouseMapper {

    @Named("toWarehouseDto")
    @Mapping(target = "batches", ignore = true)
    WarehouseDto toDto(Warehouse w);
    @Named("toListWarehouseDto")
    @IterableMapping(qualifiedByName = "toWarehouseDto")
    List<WarehouseDto> toListDto(List<Warehouse> w);
    @Named("toWarehouseCore")
    @Mapping(target = "batches", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "updatedBy", ignore = true)
    Warehouse toCore(WarehouseDto warehouseDto);
    @Named("toWarehouseCoreCopy")
    @Mapping(target = "batches", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "updatedBy", ignore = true)
    Warehouse toCoreCopy(WarehouseDto warehouseDto);
    @Named("toWarehouseListCore")
    @IterableMapping(qualifiedByName = "toWarehouseCoreCopy")
    List<Warehouse> toListCore(List<WarehouseDto> warehouseDtos);

    @Named("toWarehouseDtoWithProductsDto")
    @Mapping(source = "batches",target = "batches",qualifiedByName = "toBatchDtoOnly")
    WarehouseDto toDtoWithProductsDto(Warehouse warehouse);

}
