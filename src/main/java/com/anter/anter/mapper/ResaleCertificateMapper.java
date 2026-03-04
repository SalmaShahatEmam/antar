package com.anter.anter.mapper;

import com.anter.anter.dto.images.ResaleCertificateDto;
import com.anter.anter.model.licences.ResaleCertificate;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface ResaleCertificateMapper {
ResaleCertificateMapper INSTANCE = Mappers.getMapper(ResaleCertificateMapper.class);

    @Mapping(target = "account.accountId",source = "accountId")
    @Mapping(target = "photoFile.photoPath",source = "photoPath")
    ResaleCertificate toCore (ResaleCertificateDto businessLicenceDto);
    @Mapping(source = "account.accountId",target = "accountId")
    @Mapping(source = "photoFile.photoPath",target = "photoPath")
    ResaleCertificateDto toDto(ResaleCertificate businessLicence);

}
