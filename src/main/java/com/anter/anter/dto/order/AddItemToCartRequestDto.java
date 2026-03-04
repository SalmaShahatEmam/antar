package com.anter.anter.dto.order;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AddItemToCartRequestDto {
    @NotNull(message = "Product Batch ID cannot be null")
    private Long productId;
     private Integer quantity;
}
