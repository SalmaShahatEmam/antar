package com.anter.anter.model.products;

import com.anter.anter.model.audit.AuditableEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@EqualsAndHashCode(callSuper = true)
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductLifecycleEvent extends AuditableEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Enumerated(EnumType.STRING) // (L1)
    @Column(name = "event_type", nullable = false)
    private ProductLifecycleEventType eventType; // MANUFACTURED, PACKAGED, SHIPPED, RECEIVED
    private LocalDateTime eventTimestamp;
    private String performedBy; // DUNS of entity performing the action
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_batch_id",nullable = true)
    private ProductBatch productBatch;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id",nullable = false)
    private Products product;
}
