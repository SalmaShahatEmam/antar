package com.anter.anter.mapper;

import com.anter.anter.config.helperGenericMapper.HelperMapper;
import com.anter.anter.dto.products.PrefferredSupplierDto;
import com.anter.anter.dto.products.SupplierCreateDto;
import com.anter.anter.dto.user.profile.AccountSupplierDto;
import com.anter.anter.model.products.PrefferedSupplier;
import com.anter.anter.model.users.Account;
import org.mapstruct.*;
import org.mapstruct.factory.Mappers;
import java.util.*;
@Mapper(componentModel = "spring",uses = { AccountMapper.class})
public abstract class SupplierMapper {
    @Named("toCoreSupplier")
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "updatedBy", ignore = true)
    @Mapping(target = "batches",ignore = true)
    @Mapping(target = "account.accountType", source = "accountType")
    @Mapping(target = "account.businessName", source = "businessName")
    @Mapping(target = "account.businessInfo", source = "businessInfo")
    @Mapping(target = "account.primaryContactName", source = "primaryContactName")
    @Mapping(target = "account.phoneNumber", source = "phoneNumber")
    @Mapping(target = "account.businessLicenceNumber", source = "businessLicenceNumber")
    @Mapping(target = "account.businessLicenceExpirationDate", source = "businessLicenceExpirationDate")
    @Mapping(target = "account.federalTaxID", source = "federalTaxID")
    @Mapping(target = "account.shippingAddress.addressLine1", source = "shippingAddressLine1")
    @Mapping(target = "account.shippingAddress.addressLine2", source = "shippingAddressLine2")
    @Mapping(target = "account.shippingAddress.city", source = "shippingCity")
    @Mapping(target = "account.shippingAddress.state", source = "shippingState")
    @Mapping(target = "account.shippingAddress.zipCode", source = "shippingZipCode")
    @Mapping(target = "account.billingAddress.addressLine1", source = "billingAddressLine1")
    @Mapping(target = "account.billingAddress.addressLine2", source = "billingAddressLine2")
    @Mapping(target = "account.billingAddress.city", source = "billingCity")
    @Mapping(target = "account.billingAddress.state", source = "billingState")
    @Mapping(target = "account.billingAddress.zipCode", source = "billingZipCode")
    @Mapping(target = "account.faxNumber", source = "faxNumber")
    @Mapping(target = "account.deaNumber", source = "deaNumber")
    @Mapping(target = "account.registrationDate", source = "registrationDate")
    @Mapping(target = "account.statePharmacyLicenseNumber", source = "statePharmacyLicenseNumber")
    @Mapping(target = "account.createdAt", ignore = true)
    @Mapping(target = "account.createdBy", ignore = true)
    @Mapping(target = "account.updatedAt", ignore = true)
    @Mapping(target = "account.updatedBy", ignore = true)
    @Mapping(target = "account.user", ignore = true)
    @Mapping(target = "account.tier",ignore = true)
    @Mapping(target = "account.terms",ignore = true)
    @Mapping(target = "account.wallet",ignore = true)
    @Mapping(target = "account.product",ignore = true)
    @Mapping(target = "account.addressDetailsList",ignore = true)
    @Mapping(target = "account.salesOrders",ignore = true)
    @Mapping(target = "account.businessLicence",ignore = true)
    @Mapping(target = "account.resaleCertificate",ignore = true)
    @Mapping(target = "account.deaCertificate",ignore = true)
    @Mapping(target = "account.statePharmacyLicence",ignore = true)
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    public abstract   PrefferedSupplier toCore(AccountSupplierDto dto);
    @Named("toCoreSupplierOnly")
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "updatedBy", ignore = true)
    @Mapping(target = "batches",ignore = true)
    @Mapping(target = "account.createdAt", ignore = true)
    @Mapping(target = "account.createdBy", ignore = true)
    @Mapping(target = "account.updatedAt", ignore = true)
    @Mapping(target = "account.updatedBy", ignore = true)
    @Mapping(target = "account.user", ignore = true)
    @Mapping(target = "account.tier",ignore = true)
    @Mapping(target = "account.terms",ignore = true)
    @Mapping(target = "account.wallet",ignore = true)
    @Mapping(target = "account.product",ignore = true)
    @Mapping(target = "account.addressDetailsList",ignore = true)
    @Mapping(target = "account.salesOrders",ignore = true)
    @Mapping(target = "account.businessLicence",ignore = true)
    @Mapping(target = "account.resaleCertificate",ignore = true)
    @Mapping(target = "account.deaCertificate",ignore = true)
    @Mapping(target = "account.statePharmacyLicence",ignore = true)
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    public abstract   PrefferedSupplier toCoreFromPrefer(PrefferredSupplierDto dto);


    @Named("toSupplierDto")
    @Mapping(source = "account.accountType", target = "account.accountType")
    @Mapping(source = "account.businessName", target  = "account.businessName")
    @Mapping(source = "account.businessInfo", target = "account.businessInfo")
    @Mapping(source = "account.primaryContactName", target = "account.primaryContactName")
    @Mapping(source = "account.phoneNumber", target = "account.phoneNumber")
    @Mapping(source = "account.businessLicenceNumber", target = "account.businessLicenceNumber")
    @Mapping(source = "account.businessLicenceExpirationDate", target = "account.businessLicenceExpirationDate")
    @Mapping(source = "account.federalTaxID", target = "account.federalTaxID")
    @Mapping(source = "account.shippingAddress.addressLine1", target = "account.shippingAddressLine1")
    @Mapping(source = "account.shippingAddress.addressLine2", target = "account.shippingAddressLine2")
    @Mapping(source = "account.shippingAddress.city", target = "account.shippingCity")
    @Mapping(source = "account.shippingAddress.state", target = "account.shippingState")
    @Mapping(source = "account.shippingAddress.zipCode", target = "account.shippingZipCode")
    @Mapping(source = "account.billingAddress.addressLine1", target = "account.billingAddressLine1")
    @Mapping(source = "account.billingAddress.addressLine2", target = "account.billingAddressLine2")
    @Mapping(source = "account.billingAddress.city", target = "account.billingCity")
    @Mapping(source = "account.billingAddress.state", target = "account.billingState")
    @Mapping(source = "account.billingAddress.zipCode", target = "account.billingZipCode")
    @Mapping(source = "account.faxNumber", target = "account.faxNumber")
    @Mapping(source = "account.deaNumber", target = "account.deaNumber")
    @Mapping(source = "account.registrationDate", target = "account.registrationDate")
    @Mapping(source = "account.statePharmacyLicenseNumber", target = "account.statePharmacyLicenseNumber")
    @Mapping(target = "account.businessLicence",ignore = true)
    @Mapping(target = "account.resaleCertificate",ignore = true)
    @Mapping(target = "account.deaCertificate",ignore = true)
    @Mapping(target = "account.statePharmacyLicence",ignore = true)
    @Mapping(target = "batches" ,ignore = true)
    public abstract PrefferredSupplierDto toDto(PrefferedSupplier prefferedSupplier);
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "updatedBy", ignore = true)
    @Mapping(target = "batches",ignore = true)
    @Mapping(target = "account.accountType", source = "accountType")
    @Mapping(target = "account.businessName", source = "businessName")
    @Mapping(target = "account.businessInfo", source = "businessInfo")
    @Mapping(target = "account.primaryContactName", source = "primaryContactName")
    @Mapping(target = "account.phoneNumber", source = "phoneNumber")
    @Mapping(target = "account.businessLicenceNumber", source = "businessLicenceNumber")
    @Mapping(target = "account.businessLicenceExpirationDate", source = "businessLicenceExpirationDate")
    @Mapping(target = "account.federalTaxID", source = "federalTaxID")
    @Mapping(target = "account.shippingAddress.addressLine1", source = "shippingAddressLine1")
    @Mapping(target = "account.shippingAddress.addressLine2", source = "shippingAddressLine2")
    @Mapping(target = "account.shippingAddress.city", source = "shippingCity")
    @Mapping(target = "account.shippingAddress.state", source = "shippingState")
    @Mapping(target = "account.shippingAddress.zipCode", source = "shippingZipCode")
    @Mapping(target = "account.billingAddress.addressLine1", source = "billingAddressLine1")
    @Mapping(target = "account.billingAddress.addressLine2", source = "billingAddressLine2")
    @Mapping(target = "account.billingAddress.city", source = "billingCity")
    @Mapping(target = "account.billingAddress.state", source = "billingState")
    @Mapping(target = "account.billingAddress.zipCode", source = "billingZipCode")
    @Mapping(target = "account.faxNumber", source = "faxNumber")
    @Mapping(target = "account.deaNumber", source = "deaNumber")
    @Mapping(target = "account.registrationDate", source = "registrationDate")
    @Mapping(target = "account.statePharmacyLicenseNumber", source = "statePharmacyLicenseNumber")
    @Mapping(target = "account.createdAt", ignore = true)
    @Mapping(target = "account.createdBy", ignore = true)
    @Mapping(target = "account.updatedAt", ignore = true)
    @Mapping(target = "account.updatedBy", ignore = true)
    @Mapping(target = "account.user", ignore = true)
    @Mapping(target = "account.tier",ignore = true)
    @Mapping(target = "account.terms",ignore = true)
    @Mapping(target = "account.wallet",ignore = true)
    @Mapping(target = "account.product",ignore = true)
    @Mapping(target = "account.addressDetailsList",ignore = true)
    @Mapping(target = "account.salesOrders",ignore = true)
    @Mapping(target = "account.businessLicence",ignore = true)
    @Mapping(target = "account.resaleCertificate",ignore = true)
    @Mapping(target = "account.deaCertificate",ignore = true)
    @Mapping(target = "account.statePharmacyLicence",ignore = true)
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
      public abstract PrefferedSupplier updateSupplierFromDto(AccountSupplierDto dto,
                                                              @MappingTarget PrefferedSupplier supplier);
    @Named("toListSupplierDto")
    @IterableMapping(qualifiedByName = "toSupplierDto")
    public abstract List<PrefferredSupplierDto> toListDto(List<PrefferedSupplier> prefferedSupplier);
    @Named("toPrefferedSupplierDtoWithProductsDto") //we want do batches here donoot forget
    @Mapping(target = "account",source = "account",qualifiedByName = "mapToAccountDtoToSupplier")
  abstract   PrefferredSupplierDto toDtoWithAll(PrefferedSupplier prefferedSupplier);

    @IterableMapping(qualifiedByName = "toPrefferedSupplierDtoWithProductsDto")

   abstract List<PrefferredSupplierDto> toListDtoWithAll(List<PrefferedSupplier> prefferedSupplier);

    @AfterMapping
    protected void setAccountRelation(@MappingTarget PrefferedSupplier supplier, AccountSupplierDto dto) {
        Account account = supplier.getAccount();
        if (account != null) {
            if (account.getShippingAddress() != null) {
                account.getShippingAddress().setAccount(account);
            }
            if (account.getBillingAddress() != null) {
                account.getBillingAddress().setAccount(account);
            }
        }
    }
}
