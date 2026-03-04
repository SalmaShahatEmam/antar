package com.anter.anter.model.order;

import com.anter.anter.model.audit.AuditableEntity;
import com.anter.anter.model.products.ProductBatch;
import com.anter.anter.model.products.Products;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString(exclude = {"cart"})
@EqualsAndHashCode(exclude = {"cart"}, callSuper = false)
public class CartItem extends AuditableEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_batch_id", nullable = true)
    private ProductBatch productBatch; // الربط مع Products (المنتج العام)
    @ManyToOne(fetch = FetchType.LAZY)
    private Products product;
    private Integer quantity; // الكمية المطلوبة من المنتج ده
    private BigDecimal pricePerUnit;
    @ManyToOne
    @JoinColumn(name = "cart_id")
    private Cart cart;

}
