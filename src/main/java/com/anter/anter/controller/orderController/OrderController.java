package com.anter.anter.controller.orderController;

import com.anter.anter.config.jwt.TokenHandler;
import com.anter.anter.dto.order.CheckoutRequestDto;
import com.anter.anter.dto.order.SalesOrderDto;
import com.anter.anter.dto.order.UpdateOrderItemDto;
import com.anter.anter.dto.user.messageModel.MessageModel;
import com.anter.anter.dto.user.messageModel.MessageToAll;
import com.anter.anter.mapper.SaleOrderMapper;
import com.anter.anter.model.order.SalesOrder;
import com.anter.anter.service.orderService.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.*;
@RequestMapping("/order")
@ConditionalOnProperty(
        value = "spring.kafka.enabled",
        havingValue = "false"
)
@RestController
public class OrderController {
    @Autowired
    private OrderService orderService;
    @Autowired
    private SaleOrderMapper saleOrderMapper;
    @Autowired
    private TokenHandler tokenHandler;
    @PostMapping("/place")
    public ResponseEntity<SalesOrderDto> placeOrderS(@RequestHeader("Authorization") String key,
                                                    @RequestBody CheckoutRequestDto checkoutRequest) {
            String tokenParse = key.substring(7);
            String email=  tokenHandler.getEmail(tokenParse);
            SalesOrderDto orderDto = orderService.placeOrder(email, checkoutRequest);
            return ResponseEntity.ok(orderDto);
    }

    @PostMapping("/approve-admin/{orderId}")
    public ResponseEntity<SalesOrderDto> approveOrder(
            @PathVariable Long orderId,@RequestHeader("Authorization") String key) {
        try {
            String tokenParse = key.substring(7);
            String email=  tokenHandler.getEmail(tokenParse);
            SalesOrder approvedOrder = orderService.approveOrder(orderId, email);
            SalesOrderDto orderDto = saleOrderMapper.toDto(approvedOrder);
            return ResponseEntity.ok(orderDto);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    @GetMapping("/get-order/{orderId}")
    public ResponseEntity<SalesOrderDto> getOrderByOrderId(@PathVariable Long orderId){
        return ResponseEntity.ok(orderService.getOrderDetails(orderId));
    }
    @PatchMapping("/update-order/{orderId}")
    public  ResponseEntity<MessageToAll> updateOder(@PathVariable Long orderId,
                                                    @RequestHeader("Authorization") String key,
                                                    @RequestBody List<UpdateOrderItemDto> orderItemDtoList){
        String tokenParse = key.substring(7);
        String email=  tokenHandler.getEmail(tokenParse);
        return ResponseEntity.ok(orderService.updateOrderItems(orderId, email, orderItemDtoList));
    }
}
