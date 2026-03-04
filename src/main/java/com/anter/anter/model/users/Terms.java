package com.anter.anter.model.users;

import com.anter.anter.model.audit.AuditableEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class Terms extends AuditableEntity {
@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long termId;
    private boolean isCach;
    private boolean isTerm30;
    private boolean isTerm60;
    @OneToOne(fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    @JoinColumn(name = "account_id",unique = true)
    private Account account;
}
