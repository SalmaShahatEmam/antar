package com.anter.anter.model.products;

import com.anter.anter.model.licences.PhotoFile;
import com.anter.anter.model.users.Account;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class ProductPhoto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY,cascade = CascadeType.ALL)
    @JoinColumn(name = "photo_file_id")
    @JsonManagedReference("product-photo")
    private PhotoFile photoFile;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id",unique = true)
    @JsonManagedReference("product-productPhoto")
    private Products product;
}
