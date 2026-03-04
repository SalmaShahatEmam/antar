package com.anter.anter.dto.products.productEventDto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductVrsDto {
    private String gtin;
    private String serialNumber;
    private String lotNumber;
    private String expirationDate;
}
