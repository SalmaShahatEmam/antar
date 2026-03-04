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
public class UpdateUserDto {
        @NotNull

        private Long id;

        @NotBlank
        private String email;


        @NotBlank
        private String accountType;


        private String businessName;


        private String businessInfo;


        private String primaryContactName;


        private String phoneNumber;

        private String businessLicenceNumber;
        @NotNull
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

        private MultipartFile businessLicence;
        private MultipartFile statePharmacyLicence;
        private MultipartFile deaCertificate;
        private MultipartFile resaleCertificate;

        @NotEmpty
        private List<String> role;

        private Boolean isCach;
        private Boolean isTerm30;
        private Boolean isTerm60;
        private Long tierId;


}
