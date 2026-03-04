package com.anter.anter.model.products;

import com.anter.anter.config.audit.AuditableListener;
import com.anter.anter.config.helperGenericMapper.HelperIdEntity;
import com.anter.anter.model.audit.AuditableEntity;
import com.anter.anter.model.order.Shipment;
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
public class Warehouse  extends AuditableEntity  implements HelperIdEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(length = 1000)
    private String name;
    private String location;

    @OneToMany(mappedBy = "warehouse",fetch = FetchType.LAZY)
    private List<Batch> batches;
    private String dunsNumber;

    @OneToMany(mappedBy = "warehouse", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Shipment> shipments;
}
