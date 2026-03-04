package com.anter.anter.model.users;

import com.anter.anter.model.addresses.AddressDetails;
import com.anter.anter.model.audit.AuditableEntity;
import com.anter.anter.model.licences.BusinessLicence;
import com.anter.anter.model.licences.DeaCertificate;
import com.anter.anter.model.licences.ResaleCertificate;
import com.anter.anter.model.licences.StatePharmacyLicence;
import com.anter.anter.model.addresses.BillingAddress;
import com.anter.anter.model.addresses.ShippingAddress;
import com.anter.anter.model.order.SalesOrder;
import com.anter.anter.model.products.BulkProduct;
import com.anter.anter.model.products.PrefferedSupplier;
import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import java.util.*;

import java.time.LocalDate;

@Entity
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class Account extends AuditableEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long accountId;

    @NotNull
    private String accountType;


    private String businessName;
    private String dunsNumber;


    private String businessInfo;


    private String primaryContactName;


    private String phoneNumber;


    private String businessLicenceNumber;

    private String statePharmacyLicenseNumber;

    private String StateLicenceJurisdiction;


    private LocalDate businessLicenceExpirationDate;


    private String federalTaxID;

    private String faxNumber;


    private String deaNumber;

    @ManyToOne
    @JoinColumn(name = "tier_id")
    private Tier tier;

    @OneToOne(mappedBy = "account", fetch = FetchType.LAZY,cascade = CascadeType.ALL,orphanRemoval = true)
    private Terms terms;
    @OneToOne(mappedBy = "account", fetch = FetchType.LAZY,cascade = CascadeType.ALL,orphanRemoval = true)
    private Wallet wallet;

    @OneToMany(mappedBy = "account", fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    private List<BulkProduct> product;
    @OneToOne(mappedBy = "account",fetch = FetchType.LAZY)
    private PrefferedSupplier prefferedSupplier;

    @NotNull(message = "Registration Date is required")
    private LocalDate registrationDate;


    private Boolean isAccountStatus=false;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", unique = true)
    private User user;

    @OneToOne(mappedBy = "account", fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    private ShippingAddress shippingAddress;
    @OneToOne(mappedBy = "account", fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    private BillingAddress billingAddress;

   @OneToMany(mappedBy = "account",fetch = FetchType.LAZY,cascade = CascadeType.ALL,orphanRemoval = true)
   private List<AddressDetails> addressDetailsList;
   @OneToMany(mappedBy = "account",fetch = FetchType.LAZY,cascade = CascadeType.ALL,orphanRemoval = true)
   private List<SalesOrder> salesOrders;


    @OneToOne(mappedBy = "account", fetch = FetchType.LAZY,cascade = CascadeType.ALL)
    @JsonBackReference("account-businessLicence")
    private BusinessLicence businessLicence;
    @OneToOne(mappedBy = "account", fetch = FetchType.LAZY,cascade = CascadeType.ALL)
    @JsonBackReference("account-statePharmacyLicence")
    private StatePharmacyLicence statePharmacyLicence;
    @OneToOne(mappedBy = "account", fetch = FetchType.LAZY,cascade = CascadeType.ALL)
    @JsonBackReference("account-deaCertificate")
    private DeaCertificate deaCertificate;
    @JsonBackReference("account-resaleCertificate")
    @OneToOne(mappedBy = "account", fetch = FetchType.LAZY,cascade = CascadeType.ALL)
    private ResaleCertificate resaleCertificate;

}
