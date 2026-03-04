package com.anter.anter.mapper;

import com.anter.anter.dto.admin.AccountDto;
import com.anter.anter.dto.user.profile.AccountSupplierDto;
import com.anter.anter.model.users.Account;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

@Mapper(componentModel = "spring",uses = SupplierMapper.class)
public interface AccountMapper {
    @Named("mapToAccountToSupplier")
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "updatedBy", ignore = true)
    @Mapping(target = "user", ignore = true)
    @Mapping(target = "tier",ignore = true)
    @Mapping(target = "terms",ignore = true)
    @Mapping(target = "wallet",ignore = true)
    @Mapping(target = "product",ignore = true)
    @Mapping(target = "addressDetailsList",ignore = true)
    @Mapping(target = "salesOrders",ignore = true)
    @Mapping(target = "businessLicence",ignore = true)
    @Mapping(target = "resaleCertificate",ignore = true)
    @Mapping(target = "deaCertificate",ignore = true)
    @Mapping(target = "statePharmacyLicence",ignore = true)
    Account mapToAccount(AccountSupplierDto accountDto);
    @Named("mapToAccountDtoToSupplier")
    @Mapping(target = "tierId",source = "tier.tierId")
    @Mapping(target = "businessLicence",ignore = true)
    @Mapping(target = "resaleCertificate",ignore = true)
    @Mapping(target = "deaCertificate",ignore = true)
    @Mapping(target = "statePharmacyLicence",ignore = true)
    AccountSupplierDto mapToAccountDto(Account account);
}
