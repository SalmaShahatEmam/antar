package com.anter.anter.dto.products;

import lombok.*;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class BestSellerDto {
    private Long productId;
    private Long totalSold;

}
