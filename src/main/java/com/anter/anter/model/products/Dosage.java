package com.anter.anter.model.products;

import com.anter.anter.config.helperGenericMapper.HelperIdEntity;
import com.anter.anter.model.audit.AuditableEntity;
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

public class Dosage extends AuditableEntity  implements HelperIdEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String dosageName;
    @OneToMany(mappedBy = "dosage",fetch = FetchType.LAZY)
    private List<Products> products;
}
