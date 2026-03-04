package com.anter.anter.mapper;

import com.anter.anter.dto.products.DosageDto;
import com.anter.anter.model.products.Dosage;
import org.mapstruct.IterableMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.util.*;

@Mapper(componentModel = "spring", uses = ProductLightMapper.class)
public interface DosageMapper {
    @Mapping(target = "products", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "updatedBy", ignore = true)
    Dosage toCore(DosageDto dto);

    @Named("toDosageDto")
    @Mapping(target = "products", ignore = true)
    DosageDto toDto(Dosage dosage);

    @IterableMapping(qualifiedByName = "toDosageDto")
    List<DosageDto> toListDto(List<Dosage> dosageList);

    @Named("toDosageDtoWithProductsDto")
    @Mapping(target = "products", source = "products", qualifiedByName = "toDtoOnlyList")
    DosageDto toDtoWithProductsDto(Dosage dosage);
}
