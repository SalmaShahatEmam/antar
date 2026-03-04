package com.anter.anter.model.users;

import com.anter.anter.model.audit.AuditableEntity;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.domain.Auditable;

@Entity
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class Comment extends AuditableEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String email;
    private String comment;
    private double rate;
}
