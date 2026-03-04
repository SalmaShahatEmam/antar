package com.anter.anter.model.order.enums;
public enum ShipmentStatus {
    PENDING,        // Shipment not yet started
    PREPARING,      // Order items being picked/packed
    SHIPPED,        // Order has left the warehouse
    IN_TRANSIT,     // Order is on its way
    DELIVERED,      // Order received by customer
    FAILED_DELIVERY, // Attempted delivery failed
    RETURNED        // Order returned to warehouse
}
