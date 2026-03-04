package com.anter.anter.model.order;

import com.anter.anter.model.audit.AuditableEntity;
import com.anter.anter.model.order.enums.ApprovalStatus;
import com.anter.anter.model.order.enums.OrderStatus;
import com.anter.anter.model.order.enums.PaymentMethod;
import com.anter.anter.model.users.Account;
import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;

@Entity
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class SalesOrder extends AuditableEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    LocalDateTime orderDate;
    @Enumerated(EnumType.STRING)
    private  OrderStatus orderStatus;
    private BigDecimal totalAmount;
    private BigDecimal discountAmount;
    private BigDecimal paidAmount = BigDecimal.ZERO; // New field: Amount actually paid
    private BigDecimal remainingAmount;
    private BigDecimal finalAmount;
    private BigDecimal shipmentAmount;
    private Boolean isPaid;
    @Enumerated(EnumType.STRING) // Add payment method to order
    private PaymentMethod paymentMethod;
    private String  orderSignature;

    private Long shippingId;
    private String shippingAddressLine1;
    private String shippingAddressLine2;
    private String shippingCity;
    private String shippingState;
    private String shippingZipCode;
    private String shippingCountry;
    private String shippingRecipientName;
    private String shippingPhoneNumber;
    private String customerNotes;// Added this field based on DTO

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "account_id")
    Account account;
    @OneToMany(mappedBy = "salesOrder", cascade = CascadeType.ALL, fetch = FetchType.LAZY,orphanRemoval = true)
    List<SaleOrderItem> items;

    @OneToMany(mappedBy = "salesOrder", cascade = CascadeType.ALL, fetch = FetchType.LAZY,orphanRemoval = true)
    List<Shipment> shipment;


    @OneToMany(mappedBy = "order",fetch = FetchType.LAZY, cascade = CascadeType.ALL,orphanRemoval = true)
    private List<Invoice> invoice;

    @OneToOne(mappedBy = "order", cascade = CascadeType.ALL,orphanRemoval = true)
    private Payment payment;
    @OneToMany(mappedBy = "order", cascade = CascadeType.PERSIST)
    private List<BackorderItem> backorderItems;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ApprovalStatus approvalStatus = ApprovalStatus.PENDING;
}
