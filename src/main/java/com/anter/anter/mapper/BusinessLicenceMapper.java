package com.anter.anter.mapper;

import com.anter.anter.dto.images.BusinessLicenceDto;
import com.anter.anter.model.licences.BusinessLicence;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface BusinessLicenceMapper {

     BusinessLicenceMapper INSTANCE = Mappers.getMapper(BusinessLicenceMapper.class);
     @Mapping(target = "account.accountId",source = "accountId")
     @Mapping(target = "photoFile.photoPath",source = "photoPath")
     BusinessLicence toCore (BusinessLicenceDto businessLicenceDto);
    @Mapping(source = "account.accountId",target = "accountId")
    @Mapping(source = "photoFile.photoPath",target = "photoPath")
     BusinessLicenceDto toDto(BusinessLicence businessLicence);

}
