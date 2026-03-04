package com.anter.anter.dto.order;

import com.anter.anter.model.order.SalesOrder;
import com.anter.anter.model.order.enums.PaymentStatus;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
@Data
public class PaymentDto {

    private Long id;
    private String paymentType;
    private LocalDateTime paymentDate;
    private BigDecimal amount;
    private String transactionId;
    private PaymentStatus paymentStatus;
}
