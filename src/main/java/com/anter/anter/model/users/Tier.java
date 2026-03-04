package com.anter.anter.model.users;

import com.anter.anter.model.audit.AuditableEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class Tier extends AuditableEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long tierId;
    @NotNull
    private double percentageTier;
    private String tierType;
    @OneToMany(mappedBy = "tier",fetch = FetchType.LAZY)
    private List<Account> account;
}
