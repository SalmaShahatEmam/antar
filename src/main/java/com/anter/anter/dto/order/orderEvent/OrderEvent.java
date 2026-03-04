package com.anter.anter.dto.order.orderEvent;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;
@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderEvent implements Serializable { // Implement Serializable for Kafka
    private Long orderId;
    private String userEmail;
    private LocalDateTime eventTimestamp;
    private String eventType; // e.g., "ORDER_PLACED", "ORDER_FAILED"
    private String message;
    // Add more details relevant for downstream consumers if needed
}
