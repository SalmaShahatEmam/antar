package com.anter.anter.model.products;

import com.anter.anter.config.audit.AuditableListener;
import com.anter.anter.model.audit.AuditableEntity;
import jakarta.persistence.*;
import lombok.*;

import java.util.*;
import java.time.LocalDate;

@Entity
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class Batch extends AuditableEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String lotNumber;                 // رقم التشغيله
    private LocalDate expiryDate;            // تاريخ الصلاحية
    private String packagingInfo;
    @Column(name = "po_number")
    private String purchaseOrderNumber;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "warehouse_id")
    private Warehouse warehouse;
     @ManyToOne(fetch = FetchType.LAZY)
     @JoinColumn(name = "preferredSupplier_id")
     private PrefferedSupplier prefferedSupplier;

    @OneToMany(mappedBy = "batch", cascade = CascadeType.ALL,fetch = FetchType.LAZY)
    private List<ProductBatch> productBatches;

}
