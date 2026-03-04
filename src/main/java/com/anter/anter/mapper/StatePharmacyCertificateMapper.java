package com.anter.anter.mapper;

import com.anter.anter.dto.images.StatePharmacyLicenceDto;
import com.anter.anter.model.licences.StatePharmacyLicence;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface StatePharmacyCertificateMapper {

StatePharmacyCertificateMapper INSTANCE = Mappers.getMapper(StatePharmacyCertificateMapper.class);
    @Mapping(target = "account.accountId",source = "accountId")
    @Mapping(target = "photoFile.photoPath",source = "photoPath")
    StatePharmacyLicence toCore (StatePharmacyLicenceDto businessLicenceDto);
    @Mapping(source = "account.accountId",target = "accountId")
    @Mapping(source = "photoFile.photoPath",target = "photoPath")
    StatePharmacyLicenceDto toDto(StatePharmacyLicence businessLicence);
}
