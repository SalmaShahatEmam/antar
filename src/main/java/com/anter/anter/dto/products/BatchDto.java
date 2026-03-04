package com.anter.anter.dto.products;

import com.anter.anter.dto.products.productEventDto.ProductTraceabilityDto;
import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
@JsonInclude(JsonInclude.Include.NON_EMPTY)
@JsonIdentityInfo(generator = ObjectIdGenerators.PropertyGenerator.class, property = "id")
public class BatchDto {
    private Long id;
    private String lotNumber;              // رقم التشغيله
    private LocalDate expiryDate;            // تاريخ الصلاحية
    private String packagingInfo;
    private String purchaseOrderNumber; // <-- زيادة: رقم أمر الشراء المرتبط بالدفعة دي
    private Long warehouseId;
    private String dunsNumber;
    private Long prefferedSupplierId;
    private String comment;
    private List<ProductBatchesDto> productBatches;
}
