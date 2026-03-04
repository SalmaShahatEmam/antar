package com.anter.anter.dto.products;

import com.anter.anter.model.products.Products;
import com.anter.anter.model.products.offer.StaticOffers;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class OffersDto {
    private Long id;
    private String title;
    private Long productId;
    private String staticOffers;
}
