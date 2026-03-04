package com.anter.anter.model.products.offer;

import com.anter.anter.model.audit.AuditableEntity;
import com.anter.anter.model.products.Products;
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
public class Offers extends AuditableEntity {
  @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
  private String title;
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "product_id")
  private Products product;
  @Enumerated(EnumType.STRING)
    private StaticOffers staticOffers;

}
