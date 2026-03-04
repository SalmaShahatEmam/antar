package com.anter.anter.mapper;

import com.anter.anter.dto.products.PhotoFileDto;
import com.anter.anter.model.licences.PhotoFile;
import jdk.jfr.Name;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

@Mapper(componentModel = "spring",uses = ProductLightMapper.class)
public interface PhotoFileMapper {
   @Named("toPhotoFileOnly")
    PhotoFileDto toDto(PhotoFile photoFile);
}
