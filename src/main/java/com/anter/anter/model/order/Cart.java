package com.anter.anter.model.order;

import com.anter.anter.model.audit.AuditableEntity;
import com.anter.anter.model.users.Account;
import com.anter.anter.model.users.User;
import jakarta.persistence.*;
import lombok.*;

import java.util.*;
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString(exclude = {"cartItems"})
@EqualsAndHashCode(exclude = {"cartItems"}, callSuper = false)
public class Cart extends AuditableEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @OneToOne
    @JoinColumn(name = "user_id", unique = true, nullable = false)
    private User user;

    @OneToMany(mappedBy = "cart",fetch = FetchType.LAZY,cascade = CascadeType.ALL,orphanRemoval = true)
    private List<CartItem> cartItems;
}
