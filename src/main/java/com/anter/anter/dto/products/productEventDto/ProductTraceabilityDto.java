package com.anter.anter.dto.products.productEventDto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_EMPTY)
public class ProductTraceabilityDto implements Serializable {
    private  Long id;
    private  String ndcCode;
    private String serialNumber;
    private  String fromDuns;       // المورد (wholesaler/supplier)
    private  String toDuns;         // المستلم (retailer/pharmacy)
    private  Integer quantity;
    private Long productBatchId;

}
