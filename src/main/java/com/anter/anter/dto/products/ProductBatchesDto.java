package com.anter.anter.dto.products;

import com.anter.anter.model.products.Batch;
import com.anter.anter.model.products.InventoryTransaction;
import com.anter.anter.model.products.Pallets;
import com.anter.anter.model.products.Products;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import jakarta.persistence.Column;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Data
@JsonInclude(JsonInclude.Include.NON_EMPTY)
public class ProductBatchesDto implements Serializable {
    private Long id;
    @JsonIdentityInfo(generator = ObjectIdGenerators.PropertyGenerator.class, property = "id")
    private BatchDto batch;
    private Integer quantity;
    private String packageBarcode;
    private String lotNumber;
    private String lastInventoryType;
    @JsonFormat(pattern="yyyy-MM-dd")
    private LocalDate expiryDate;
    private Integer batchSize;
    private Boolean verify = false; // VRS verification status
    private String verifierGln; // GLN of the verifying entity
    private PalletsDto pallet;
    private String gtin; // Full DSCSA 2D barcode
    private List<InventoryTransactionsDto> inventoryTransactions;
    private Long productId;
    private String serialNumber;
    private String digitalSignature; // Base64-encoded X.509 signature
    private LocalDateTime verificationTime; // Time of VRS verification
    private String companyPrefix; // GS1 Company Prefix
    private String itemReference;
}
