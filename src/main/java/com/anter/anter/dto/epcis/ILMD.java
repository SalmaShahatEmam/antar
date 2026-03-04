package com.anter.anter.dto.epcis;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Data
@AllArgsConstructor
@NoArgsConstructor
 public class ILMD {
    private String productName;
    private String lotNumber;
    private String expirationDate;
    private Integer quantity;
    private String manufacturerId;
    private String digitalSignature;
}
