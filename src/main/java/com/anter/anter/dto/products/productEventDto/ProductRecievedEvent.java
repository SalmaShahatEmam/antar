package com.anter.anter.dto.products.productEventDto;

import lombok.Data;

import java.time.LocalDateTime;
@Data
public class ProductRecievedEvent {
    private Long productBatchId;
    private String fromDuns;
    private String toDuns;
    private Integer quantity;
    private LocalDateTime receivedDate;
    private Boolean legalPossession;           // هل تم تحويل الحيازة القانونية؟
    private Boolean authorizedTradingPartner;
    private Boolean receivedUnderDSCSA;
    private String serialNumber; // For DSCSA tracking
    private String comment;

}
