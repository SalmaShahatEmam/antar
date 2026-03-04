package com.anter.anter.dto.products.productEventDto;


import com.anter.anter.model.products.ProductLifecycleEventType;
import lombok.Data;

import java.time.LocalDateTime;
@Data
public class ProductLifeCycleEventDto {
    private Long id;
    private ProductLifecycleEventType eventType; // MANUFACTURED, PACKAGED, SHIPPED, RECEIVED
    private Integer quantity;
    private Long productId;
    private LocalDateTime eventTimestamp;
    private String performedBy; // DUNS of entity performing the action
    private Long productBatchId;

}
