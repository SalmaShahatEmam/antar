package com.anter.anter.model.order;

import com.anter.anter.model.audit.AuditableEntity;
import com.anter.anter.model.order.enums.PaymentStatus;
import com.anter.anter.model.products.Warehouse;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class Shipment extends AuditableEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime shipmentDate;
    @Enumerated(EnumType.STRING)
    private PaymentStatus status; // one of: PENDING, PARTIAL_SHIPMENT, SHIPMENT, PARTIAL_DELIVERED, DELIVERED, SUCCESS
    private String trackingNumber;
    private String carrier;// FedEx, UPS, DHL...

    @ManyToOne
    @JoinColumn(name = "order_id")
    private SalesOrder salesOrder;
    @ManyToOne
    @JoinColumn(name = "warehouse_id")
    private Warehouse warehouse;
}

