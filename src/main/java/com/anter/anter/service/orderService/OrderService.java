package com.anter.anter.service.orderService;

import com.anter.anter.dto.order.CheckoutRequestDto;
import com.anter.anter.dto.order.SalesOrderDto;
import com.anter.anter.dto.order.UpdateOrderItemDto;
import com.anter.anter.dto.user.messageModel.MessageToAll;
import com.anter.anter.model.order.CartItem;
import com.anter.anter.model.order.SalesOrder;
import com.anter.anter.model.users.Account;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.*;
import java.math.BigDecimal;

public interface OrderService {
    public SalesOrderDto placeOrder(String userEmail, CheckoutRequestDto checkoutRequest);
    public SalesOrder createSalesOrderFromCart(Account account, CheckoutRequestDto checkoutRequest,
                                               BigDecimal subtotalAmount, List<CartItem> availableCartItems);
    public SalesOrder approveOrder(Long orderId, String adminEmail) throws IOException;
    public MessageToAll updateOrderItems(Long orderId, String adminEmail, List<UpdateOrderItemDto> updates);
    public SalesOrderDto getOrderDetails(Long orderId);
    public void checkAndProcessBackorders() throws IOException;

    void processSuccessfulPayment(Long orderId) throws IOException;
}
