package com.anter.anter.model.products;

import com.anter.anter.model.users.Account;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Data
public class BulkProduct {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String itemName;
    private String ndcNumber;
    private String strength;
    private String quantity;
    private  String frequency;
    private LocalDateTime requiredBy;
    @Column(length = 2000)
    private String notes;
    @Enumerated(EnumType.STRING)
    private BulkStates status;
    private Double proposedUnitPrice;
    private LocalDateTime respondedAt;
    @Column(length = 2000)
    private String sellerNote;

    @ManyToOne
    @JoinColumn(name = "account_id")
    private Account account;
    @PrePersist
    protected void onCreate() {
        status = BulkStates.Pending;
    }

}
