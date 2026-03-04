package com.anter.anter.model.products;

import com.anter.anter.config.audit.AuditableListener;
import com.anter.anter.config.helperGenericMapper.HelperIdEntity;
import com.anter.anter.model.audit.AuditableEntity;
import com.anter.anter.model.users.Account;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.*;

@Entity
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class PrefferedSupplier  extends AuditableEntity  implements HelperIdEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String email;
    private String dunsNumber;
    @OneToOne(fetch = FetchType.LAZY,cascade = CascadeType.ALL,orphanRemoval = true)
    @JoinColumn(name = "account_id")
    private Account account;

    @OneToMany(mappedBy = "prefferedSupplier",fetch = FetchType.LAZY,cascade = CascadeType.ALL)
    private List<Batch> batches;
}
