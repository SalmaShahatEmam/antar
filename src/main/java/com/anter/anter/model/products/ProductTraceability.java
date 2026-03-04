package com.anter.anter.model.products;

import com.anter.anter.config.audit.AuditableListener;
import com.anter.anter.model.audit.AuditableEntity;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Data
public class ProductTraceability  extends AuditableEntity  {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long id;
    private  String ndcCode;
    private String serialNumber; // For DSCSA tracking
    private  String fromDuns;       // المورد (wholesaler/supplier)
    private  String toDuns;// المستلم (retailer/pharmacy)
    private  Integer quantity;
    private Boolean verify;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_batch_id") // هذا هو الربط الصحيح
    private ProductBatch productBatch; // يجب أن يرتبط بـ ProductBatch

}
