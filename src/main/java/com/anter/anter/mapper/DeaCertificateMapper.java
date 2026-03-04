package com.anter.anter.mapper;

import com.anter.anter.dto.images.DeaCertificateDto;
import com.anter.anter.model.licences.DeaCertificate;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface DeaCertificateMapper {
DeaCertificateMapper INSTANCE = Mappers.getMapper(DeaCertificateMapper.class);

    @Mapping(target = "account.accountId",source = "accountId")
    @Mapping(target = "photoFile.photoPath",source = "photoPath")
    DeaCertificate toCore (DeaCertificateDto businessLicenceDto);
    @Mapping(source = "account.accountId",target = "accountId")
    @Mapping(source = "photoFile.photoPath",target = "photoPath")
    DeaCertificateDto toDto(DeaCertificate businessLicence);

}
