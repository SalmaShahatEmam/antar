package com.anter.anter.model.order.enums;
public enum PaymentStatus {
    PENDING,    // Payment initiated but not yet confirmed
    PAID,       // Payment successfully received
    FAILED,     // Payment attempt failed
    REFUNDED,   // Payment has been refunded
    AUTHORIZED // For credit card payments, when authorized but not captured
}
