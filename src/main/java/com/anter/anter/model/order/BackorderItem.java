package com.anter.anter.model.order;

import com.anter.anter.model.audit.AuditableEntity;
import com.anter.anter.model.order.enums.BackorderStatus;
import com.anter.anter.model.products.ProductBatch;
import com.anter.anter.model.products.Products;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter

public class BackorderItem extends AuditableEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cart_id")
    private Cart cart; // optional

    @ManyToOne(fetch = FetchType.LAZY,cascade = CascadeType.PERSIST)
    @JoinColumn(name = "order_id")
    private SalesOrder order; // when promoted to order

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable = false)
    private Products product;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_batch_id")
    private ProductBatch productBatch; // nullable

    private Integer quantity; // originally requested for backorder
    private Integer remainingQuantity; // still pending

    @Enumerated(EnumType.STRING)
    private BackorderStatus status; // PENDING, PARTIAL, FULFILLED, CANCELLED


}