package com.anter.anter.model.users;

import com.anter.anter.model.audit.AuditableEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class ContactUs extends AuditableEntity {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
private String firstName;
private String lastName;
private String company;
private String email;
private String phone;
private String message;
}
