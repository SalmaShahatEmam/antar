package com.anter.anter.dto.products;

import com.anter.anter.model.products.Products;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class OffersDtoGetit {
    private Long id;
    private String title;
    private Products product;
    private String staticOffers;
}
