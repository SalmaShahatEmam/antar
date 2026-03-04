package com.anter.anter.model.products;

import com.anter.anter.model.audit.AuditableEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDateTime;
import java.util.*;
@EqualsAndHashCode(callSuper = true)
@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Pallets extends AuditableEntity
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "sscc", unique = true, nullable = false)
    @NotNull
    private String sscc; // Serial Shipping Container Code

    @Column(name = "weight_kg")
    private Double weightKg;

    @OneToMany(mappedBy = "pallet", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ProductBatch> productBatches;
}
