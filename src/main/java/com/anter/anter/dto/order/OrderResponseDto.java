package com.anter.anter.dto.order;

import com.anter.anter.model.order.enums.OrderStatus;
import com.anter.anter.model.order.enums.PaymentMethod;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@JsonInclude(JsonInclude.Include.NON_EMPTY)
public class OrderResponseDto {
 private Long orderId;
 private LocalDateTime orderDate;
 private OrderStatus orderStatus;
 private String customerEmail; // To show who placed the order
 private BigDecimal totalAmount; // Before discount
 private BigDecimal discountAmount;
 private BigDecimal finalAmount; // After discount
 private Boolean isPaid;
 private PaymentMethod paymentMethod;

 // Shipping Address Snapshot
 private String shippingAddressLine1;
 private String shippingAddressLine2;
 private String shippingCity;
 private String shippingState;
 private String shippingZipCode;
 private String shippingCountry;
 private String shippingRecipientName;
 private String shippingPhoneNumber;

 private String customerNotes;

 private List<SalesOrderItemDto> orderItems;

 // Payment details (simplified for response)
 private Long paymentId;
 private String paymentType; // The string name of the payment method
 private BigDecimal paymentAmount;
 private String paymentStatus; // e.g., PAID, AUTHORIZED, FAILED
 private String paymentTransactionId;

 // Shipment details (simplified for response)
 private Long shipmentId;
 private String shipmentStatus; // e.g., PENDING, SHIPPED
 private String trackingNumber;
 private String carrier;
}