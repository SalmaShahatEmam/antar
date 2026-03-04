package com.anter.anter.dto.admin;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;
import java.util.List;
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class AllUsers {

    private String email;

    private String accountType;


    private String businessName;


    private String businessInfo;


    private String primaryContactName;


    private String phoneNumber;

    private String businessLicenceNumber;

    private LocalDate businessLicenceExpirationDate;

    private String federalTaxID;

    private String shippingAddressLine1;

    private String shippingAddressLine2;

    private String shippingCity;

    private String shippingState;

    private String shippingZipCode;

    private String billingAddressLine1;

    private String billingAddressLine2;

    private String billingCity;
    private String billingState;
    private String billingZipCode;

    private String faxNumber;

    private String deaNumber;

    private String statePharmacyLicenseNumber;

    private String businessLicenceImage;
    private String statePharmacyLicenceImage;
    private String deaCertificateImage;
    private String resaleCertificateImage;

    private double percentTier;
    private boolean isCash;
    private boolean isTerm30;
    private boolean isTerm60;
}
