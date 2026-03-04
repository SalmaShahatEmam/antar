package com.anter.anter.dto.order;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public  class UpdateOrderItemDto {
    private Long itemId;
    private int quantity;

}
