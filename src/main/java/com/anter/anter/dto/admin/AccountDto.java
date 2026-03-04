package com.anter.anter.dto.admin;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class AccountDto {
    private Long accountId;
    private String accountType;
    @NotBlank(message = "BUSINESS NAME is required and cannot be empty")
    @Size(max = 50, message = "BUSINESS NAME cannot exceed 50 characters")
    private String businessName;
    private String dunsNumber;
    @NotBlank(message = "BUSINESS INFORMATION is required and cannot be empty")
    @Size(max = 255, message = "BUSINESS INFORMATION cannot exceed 255 characters")
    private String businessInfo;
    @NotBlank(message = "PRIMARY CONTACT NAME is required and cannot be empty")
    @Size(max = 255, message = "PRIMARY CONTACT NAME cannot exceed 255 characters")
    private String primaryContactName;
    @NotBlank(message = "Phone Number is required and cannot be empty")
    @Size(max = 20, message = "PHONE NUMBER cannot exceed 20 characters")
    private String phoneNumber;
    @Size(max = 100, message = "Business Licence Number cannot exceed 100 characters")
    private String businessLicenceNumber;
    @Size(max = 100, message = "State pharmacy Licence Number cannot exceed 100 characters")
    private String statePharmacyLicenseNumber;

    private LocalDate businessLicenceExpirationDate;
    @NotBlank(message = "FEDERAL TAX ID (EIN) is required and cannot be empty")
    @Size(max = 100, message = "FEDERAL TAX ID (EIN) cannot exceed 100 characters")
    private String federalTaxID;
    private String faxNumber;
    @Size(max = 100, message = "DEA Number cannot exceed 100 characters")
    private String deaNumber;
    private TierDto tier;
    private TermsDto terms;
    @NotNull(message = "Registration Date is required")
    private LocalDate registrationDate;
    @NotNull
    private Boolean isAccountStatus=false;
    @NotBlank
    private ShippingAddressDto shippingAddress;
    @NotBlank
    private BillingAddressDto billingAddress;
    private String businessLicencePath;
    private String statePharmacyLicencePath;
    private String deaCertificatePath;
    private String resaleCertificatePath;

}

