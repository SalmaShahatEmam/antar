package com.anter.anter.model.audit;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Data
public class AuditLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(length = 2000)
    private String username;
    private String actionType;

    private String entityType;
    private String entityId;
    @Column(length = 2000)
    private String requestDetails;

    private String reason;
    private String status;

    private String ipAddress;
    private String deviceInfo;
    private String correlationId;

    private LocalDateTime actionDate;
}
