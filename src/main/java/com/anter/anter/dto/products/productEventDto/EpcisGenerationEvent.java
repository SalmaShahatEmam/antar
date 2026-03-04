package com.anter.anter.dto.products.productEventDto;

public class EpcisGenerationEvent {
    private final Object source;
    private final Long productBatchId;
    private final String status;

    public EpcisGenerationEvent(Object source, Long productBatchId,String status) {
        this.source = source;
        this.productBatchId = productBatchId;
        this.status =status;
    }

    public Long getProductBatchId() {
        return productBatchId;
    }

    public String getStatus() {
        return status;
    }
}