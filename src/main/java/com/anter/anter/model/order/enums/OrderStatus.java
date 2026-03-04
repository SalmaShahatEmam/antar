package com.anter.anter.model.order.enums;


public enum OrderStatus {
    PENDING, // Order created, but payment not confirmed yet
   PENDING_BACKORDER,
    PROCESSING,     // Payment confirmed, order being prepared
    SHIPPED, // Order has left the warehouse
    PARTIAL_SHIPPED,
    DELIVERED,      // Order received by customer
    PARTIAL_DELIVERED,      // Order received by customer
    CANCELLED,      // Order cancelled by user or admin before shipping
    REFUNDED,       // Order returned and refunded
    FAILED          // Payment failed or other critical error
}
