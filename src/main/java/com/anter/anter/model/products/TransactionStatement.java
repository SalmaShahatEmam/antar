package com.anter.anter.model.products;

import com.anter.anter.model.audit.AuditableEntity;
import jakarta.persistence.*;
import lombok.Data;
import org.springframework.data.domain.Auditable;

import java.time.LocalDateTime;

@Entity
@Data
public class TransactionStatement extends AuditableEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDateTime shipmentDate;
    private Boolean legalPossession;           // هل تم تحويل الحيازة القانونية؟
    private Boolean authorizedTradingPartner;
    private Boolean receivedUnderDSCSA;
    private String comment;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_batch_id")
    private ProductBatch productBatch;
}
