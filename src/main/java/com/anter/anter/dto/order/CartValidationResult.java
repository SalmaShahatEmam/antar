package com.anter.anter.dto.order;

import com.anter.anter.model.order.BackorderItem;
import com.anter.anter.model.order.CartItem;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.*;
import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public  class CartValidationResult {
    private BigDecimal subtotalAmount;
    private List<CartItem> availableCartItemsForOrder;
    private List<CartItem> unavailableCartItems;
    private List<String> unavailableItemMessages;
   private List<CartItem> noBatchItems;
}