package com.anter.anter.dto.user.auth;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;
import java.util.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SignUpRequest {

    @NotBlank
    private String email;
    @NotBlank
    private String password;

    @NotBlank
    private String accountType;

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
    private Long tierId;

    private String statePharmacyLicenseNumber;

    @NotNull
    private MultipartFile businessLicence;
    private MultipartFile statePharmacyLicence;
    private MultipartFile deaCertificate;
    @NotNull
    private MultipartFile resaleCertificate;

    @NotEmpty
    private List<String> roles;
}
