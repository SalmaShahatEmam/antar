package com.anter.anter.dto.products.productEventDto;

import lombok.Data;
import java.time.LocalDateTime;
@Data
public class TransactionStatementDto {
    private LocalDateTime receivedDate;
    private Boolean legalPossession;
    private Boolean authorizedTradingPartner;
    private Boolean receivedUnderDSCSA;
    private String comment;
    private Long productBatchId;
}
