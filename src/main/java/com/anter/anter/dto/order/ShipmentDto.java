package com.anter.anter.dto.order;

import com.anter.anter.model.order.SalesOrder;
import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@JsonInclude(JsonInclude.Include.NON_EMPTY)
public class ShipmentDto {
    private Long id;

    private LocalDateTime shipmentDate;
    private String status; // one of: PENDING, PARTIAL_SHIPMENT, SHIPMENT, PARTIAL_DELIVERED, DELIVERED, SUCCESS
    private String trackingNumber;
    private String carrier;
    private SalesOrderDto salesOrder;
}
