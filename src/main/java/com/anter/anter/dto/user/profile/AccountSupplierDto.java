package com.anter.anter.dto.user.profile;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class AccountSupplierDto {
    private Long accountId;
    private Long id;
    @NotBlank(message = "Please, insert supplier email")
    private String email;

    private String accountType;

    private String dunsNumber;

    @NotBlank
    private String businessName;

    @NotBlank
    private String businessInfo;

    @NotBlank
    private String primaryContactName;

    @NotBlank
    private String phoneNumber;
    @NotBlank
    private String businessLicenceNumber;
    @NotNull
    private LocalDate businessLicenceExpirationDate;
    @NotBlank
    private String federalTaxID;
    @NotBlank
    private String shippingAddressLine1;
    @NotBlank
    private String shippingAddressLine2;
    @NotBlank
    private String shippingCity;
    @NotBlank
    private String shippingState;
    @NotBlank
    private String shippingZipCode;
    @NotBlank
    private String billingAddressLine1;
    @NotBlank
    private String billingAddressLine2;
    @NotBlank
    private String billingCity;
    @NotBlank
    private String billingState;
    @NotBlank
    private String billingZipCode;

    private String faxNumber;

    private String deaNumber;
    private Long tierId;//
    @NotNull(message = "Registration Date is required")
    private LocalDate registrationDate=LocalDate.now();


    private String statePharmacyLicenseNumber;

    @NotNull
    @JsonIgnore
    private MultipartFile businessLicence;
    @NotNull
    @JsonIgnore
    private MultipartFile statePharmacyLicence;
    @NotNull
    @JsonIgnore
    private MultipartFile deaCertificate;
    @NotNull
    @JsonIgnore
    private MultipartFile resaleCertificate;
}
