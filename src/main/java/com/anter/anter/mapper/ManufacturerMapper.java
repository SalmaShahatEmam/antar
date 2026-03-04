package com.anter.anter.mapper;

import com.anter.anter.dto.products.ManufacturerDto;
import com.anter.anter.model.products.Manufacturer;
import org.mapstruct.IterableMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.factory.Mappers;
import java.util.*;
@Mapper(componentModel = "spring",uses = ProductLightMapper.class)
public interface ManufacturerMapper {
    @Mapping(target = "products",ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "updatedBy", ignore = true)
    Manufacturer toCore(ManufacturerDto manufacturerDto);

    @Named("toManufacturerDto")
    @Mapping(target = "products",ignore = true)
    ManufacturerDto toDto(Manufacturer manufacturer);
    @Named("toManufacturerDtoWithProducts")
    @Mapping(target = "products", source = "products",qualifiedByName = "toDtoOnlyList")
    ManufacturerDto toDtoWithProductsDto(Manufacturer manufacturer);
    @Named("toManuDtoWithProducts")
    @Mapping(target = "products", source = "products",qualifiedByName = "toDtoOnlyList")
    List<ManufacturerDto> toListManufacturerDtoWithproducts(List<Manufacturer> manufacturers);
    @Named("toManuDtoOnly")
    @IterableMapping(qualifiedByName = "toManufacturerDto")
    List<ManufacturerDto> toListManufacturerDto(List<Manufacturer> manufacturers);
}
