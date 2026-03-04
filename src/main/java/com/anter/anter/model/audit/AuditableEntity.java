package com.anter.anter.model.audit;

import com.anter.anter.config.audit.AuditUtils;
import com.anter.anter.config.audit.AuditableListener;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@MappedSuperclass
@Data
public abstract class AuditableEntity {

    @Column(updatable = false,nullable = false)
    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    private String createdBy;
    private String updatedBy;

    @PrePersist
    public void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = createdAt;
        this.createdBy = AuditUtils.getCurrentUsername();
    }

    @PreUpdate
    public void onUpdate() {
        this.updatedAt = LocalDateTime.now();
        this.updatedBy = AuditUtils.getCurrentUsername();
    }
}

