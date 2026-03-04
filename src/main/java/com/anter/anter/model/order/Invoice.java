package com.anter.anter.model.order;

import com.anter.anter.model.audit.AuditableEntity;
import com.anter.anter.model.order.enums.ApprovalStatus;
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
public class Invoice extends AuditableEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime issueDate;

    private BigDecimal totalAmount;
    private BigDecimal paidAmount = BigDecimal.ZERO; // New field: Amount actually paid
    private BigDecimal remainingAmount;
    private ApprovalStatus invoiceStatus;
    private BigDecimal dueAmount;

    private Boolean isPaid;

    private String invoiceNumber;

    @Column(name = "pdf_file_path") // New field to store the path
    private String pdfFilePath;

    @ManyToOne
    @JoinColumn(name = "order_id")
    private SalesOrder order;
}

