package com.anter.anter.dto.products;

import jakarta.persistence.Column;
import lombok.Data;

@Data
public class PalletsDto {

    private Long id;

    private String sscc;

    private Double weightKg;
}
