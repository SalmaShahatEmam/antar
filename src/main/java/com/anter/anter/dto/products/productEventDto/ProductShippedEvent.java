package com.anter.anter.dto.products.productEventDto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ProductShippedEvent {
    private Long productBatchId;
    private Long orderId;
    private String fromDuns;
    private String toDuns;
    private Integer quantity;
    private LocalDateTime shipmentDate;
    private Boolean legalPossession;           // هل تم تحويل الحيازة القانونية؟
    private Boolean authorizedTradingPartner;
    private Boolean receivedUnderDSCSA;
}
