package com.anter.anter.dto.order;

import com.anter.anter.model.order.SalesOrder;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class InvoiceDto {
    private Long id;

    private LocalDateTime issueDate;

    private BigDecimal totalAmount;

    private BigDecimal paidAmount;

    private BigDecimal dueAmount;

    private Boolean isPaid;

    private String invoiceNumber;

    @OneToOne
    @JoinColumn(name = "order_id")
    private SalesOrder order;
}