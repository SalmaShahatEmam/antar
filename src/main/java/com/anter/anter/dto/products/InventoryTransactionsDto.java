package com.anter.anter.dto.products;

import com.anter.anter.model.products.Batch;
import com.anter.anter.model.products.Products;
import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@JsonInclude(JsonInclude.Include.NON_EMPTY)
public class InventoryTransactionsDto implements Serializable {
  private   Long id;
    private  LocalDateTime transactionDate;
    private String type;     // IN, OUT, ADJUSTMENT
    private String ExternalReference;
    private  Integer quantity;
    private String reference; // Order ID أو Shipment ID
   private Long productBatchId;
   private Long productId;
}
