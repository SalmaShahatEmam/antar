package com.anter.anter.mapper;

import com.anter.anter.dto.products.PalletsDto;
import com.anter.anter.model.products.Pallets;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface PalletMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "updatedBy", ignore = true)
    @Mapping(target = "productBatches", ignore = true)
    @Mapping(source = "sscc", target = "sscc")
    @Mapping(source = "weightKg", target = "weightKg")
    Pallets toCore(PalletsDto palletsDto);

    PalletsDto toDto(Pallets pallets);
}
