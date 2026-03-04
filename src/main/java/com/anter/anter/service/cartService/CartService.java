package com.anter.anter.service.cartService;

import com.anter.anter.dto.order.AddItemToCartRequestDto;
import com.anter.anter.dto.order.CartDto;
import com.anter.anter.dto.order.CartItemDto;
import com.anter.anter.dto.order.CartValidationResult;
import com.anter.anter.dto.user.messageModel.MessageToAll;
import com.anter.anter.model.order.Cart;
import com.anter.anter.model.order.CartItem;
import com.anter.anter.model.users.User;
import java.util.*;

public interface CartService {
    MessageToAll addCart(String email, AddItemToCartRequestDto addItem);
    public CartDto getUserCart(String userEmail);
    public MessageToAll removeItemFromCart(String userEmail, Long cartItemId, int quantityToRemove);
    public CartValidationResult validateAndPrepareCartForOrder(Cart cart);
     Cart getCart(User user);
}
