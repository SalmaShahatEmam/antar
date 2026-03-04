package com.anter.anter.mapper;

import com.anter.anter.dto.admin.*;
import com.anter.anter.dto.user.address.AddressDetailsDto;
import com.anter.anter.model.users.Account;
import com.anter.anter.model.addresses.AddressDetails;
import com.anter.anter.model.addresses.BillingAddress;
import com.anter.anter.model.addresses.ShippingAddress;
import com.anter.anter.model.users.Terms;
import com.anter.anter.model.users.Tier;
import com.anter.anter.model.users.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.factory.Mappers;

import java.util.*;

@Mapper(componentModel = "spring")
public interface UserMapper {

    UserMapper userMapper = Mappers.getMapper(UserMapper.class);

    @Mapping(source = "account", target = "account")
    AllUsersDto userToAllUsersDto(User user);
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "updatedBy", ignore = true)
    User userDtoToUser(UpdateUserDto updateUserDto,@MappingTarget User user);

    List<AllUsersDto> mapToListDto(List<User> users);


    @Mapping(target = "businessLicencePath", source = "account.businessLicence.photoFile.photoPath")
    @Mapping(target = "deaCertificatePath", source = "account.deaCertificate.photoFile.photoPath")
    @Mapping(target = "statePharmacyLicencePath", source = "account.statePharmacyLicence.photoFile.photoPath")
    @Mapping(target = "resaleCertificatePath", source = "account.resaleCertificate.photoFile.photoPath")
    AccountDto accountToAccountDto(Account account);


    TierDto tierToTierDto(Tier tier);
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "updatedBy", ignore = true)
    Tier tierDtoToTier(TierDto tier);
    List<TierDto> listCoreToListTierDto(List<Tier> tier);

    TermsDto termsToTermsDto(Terms terms);
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "updatedBy", ignore = true)
    Terms termsDtoToTerms(TermsDto termsDto);

    BillingAddressDto billingAddressToDto(BillingAddress billingAddress);

    ShippingAddressDto shippingAddressToDto(ShippingAddress shippingAddress);
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "updatedBy", ignore = true)
    AddressDetails dtotocore(AddressDetailsDto addressDetailsDto);
    AddressDetailsDto coreToDto(AddressDetails a);

}

