package com.anter.anter.model.order;

import com.anter.anter.model.audit.AuditableEntity;
import com.anter.anter.model.order.enums.PaymentMethod;
import com.anter.anter.model.order.enums.PaymentStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Payment extends AuditableEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String  paymentType; // WALLET, CARD, INSTALLMENT

    private LocalDateTime paymentDate;

    private BigDecimal amount;

    private String transactionId;
    @Enumerated(EnumType.STRING)
    private PaymentStatus paymentStatus; // PENDING, SUCCESS, FAILED

    @OneToOne
    @JoinColumn(name = "order_id",unique = true)
    private SalesOrder order;
}

