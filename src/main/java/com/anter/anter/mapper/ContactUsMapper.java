package com.anter.anter.mapper;

import com.anter.anter.dto.user.contactUs.ContactUsDto;
import com.anter.anter.model.users.ContactUs;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ContactUsMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "updatedBy", ignore = true)
ContactUs toCore(ContactUsDto contactUsDto);
}
