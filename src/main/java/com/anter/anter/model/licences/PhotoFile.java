package com.anter.anter.model.licences;

import com.anter.anter.model.audit.AuditableEntity;
import com.anter.anter.model.products.ProductPhoto;
import com.anter.anter.model.products.Products;
import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class PhotoFile extends AuditableEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String fileName;
    private String fileType;
    private Long fileSize;
    private  String photoPath;

@OneToOne(mappedBy = "photoFile", fetch = FetchType.LAZY)
@JsonBackReference("businessLicence-photo")
private BusinessLicence businessLicence;

@OneToOne(mappedBy = "photoFile", fetch = FetchType.LAZY)
@JsonBackReference("statePharmacyLicence-photo")
private StatePharmacyLicence statePharmacyLicence;

@OneToOne(mappedBy = "photoFile", fetch = FetchType.LAZY)
@JsonBackReference("deaCertificate-photo")
private DeaCertificate deaCertificate;

@OneToOne(mappedBy = "photoFile", fetch = FetchType.LAZY)
@JsonBackReference("resaleCertificate-photo")
private ResaleCertificate resaleCertificate;

@OneToOne(mappedBy = "photoFile", fetch = FetchType.LAZY)
@JsonBackReference("product-photo")
private ProductPhoto productPhoto;
}

