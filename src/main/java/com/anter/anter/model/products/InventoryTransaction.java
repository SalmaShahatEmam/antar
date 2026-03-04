package com.anter.anter.model.products;

import com.anter.anter.config.audit.AuditableListener;
import com.anter.anter.model.audit.AuditableEntity;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class InventoryTransaction extends AuditableEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long id;
    private LocalDateTime transactionDate;
    private  String type;     // IN, OUT, ADJUSTMENT
    private String externalReference;
    private Integer quantity;
    private  String reference; // Order ID أو Shipment ID
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_batch_id")
    private ProductBatch productBatch;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id",nullable = false)
    private Products product;
}
