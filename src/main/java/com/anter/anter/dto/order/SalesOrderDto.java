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
public class SalesOrderDto {
 private Long id;
 private LocalDateTime orderDate;
 private OrderStatus orderStatus;
 private BigDecimal totalAmount;
 private BigDecimal discountAmount;
 private BigDecimal paidAmount = BigDecimal.ZERO; // New field: Amount actually paid
 private BigDecimal remainingAmount;
 private BigDecimal shipmentAmount;
 private BigDecimal finalAmount;
 private Boolean isPaid;
 private PaymentMethod paymentMethod;
 private String  orderSignature;

 // Shipping address snapshot
 private Long shippingId;
 private String shippingAddressLine1;
 private String shippingAddressLine2;
 private String shippingCity;
 private String shippingState;
 private String shippingZipCode;
 private String shippingCountry;
 private String shippingRecipientName;
 private String shippingPhoneNumber;
 private Long accountId; // Reference to the account that placed the order

 private List<SalesOrderItemDto> items;
 private List<ShipmentDto> shipment;
 private List<InvoiceDto> invoice;
 private PaymentDto payment;
}