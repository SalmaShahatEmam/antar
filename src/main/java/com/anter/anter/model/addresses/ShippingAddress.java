package com.anter.anter.model.addresses;

import com.anter.anter.model.audit.AuditableEntity;
import com.anter.anter.model.users.Account;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class ShippingAddress extends AuditableEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank( message = "Address Line1 is required and cannot be empty")
    private String addressLine1;
    @NotBlank( message = "Address Line2 is required and cannot be empty")
    private String addressLine2;
    @NotBlank( message = "City is required and cannot be empty")
    private String city;
    @NotBlank( message = "State is required and cannot be empty")
    private String state;
    @NotBlank( message = "Zip code is required and cannot be empty")
    private String zipCode;
    @OneToOne(fetch = FetchType.LAZY,cascade = CascadeType.ALL)
    @JoinColumn(name = "account_id")
    private Account account;
    @NotBlank( message = "name is required and cannot be empty")
    private String name="Shipping address";
}
