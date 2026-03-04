package com.anter.anter.dto.products;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Data
public class ProductDtoForm {
    private Long id;
    @NotBlank(message = "Item name is required")
    private String itemName;
    @NotBlank(message = "Company Prefix is required")
    private String companyPrefix;
    @NotBlank(message = "Item Reference is required")// الجزء الأول من GTIN (مثل 0123456)
    private String itemReference;
    @NotBlank(message = "Gtin is required")// الجزء الأول من GTIN (مثل 0123456)
    private String gtin;
    @NotBlank(message = "NDC Code is required")
    private String ndcCode;

    @NotBlank(message = "Barcode is required")
    private String barcode;

    @NotBlank(message = "Brand Generic is required")
    private String brandGeneric;

    @NotBlank(message = "Brand Name is required")
    private String brandName;

    @NotBlank(message = "OTC/Prescription is required")
    private String otcPrescription;
    @NotBlank(message = "Strength is required")
    private String strength;

    @NotBlank(message = "Pack Size is required")
    private String packSize;

    @NotNull(message = "Unit Price is required")
    private BigDecimal unitPrice;

    @NotBlank(message = "Packaging UOM is required")
    private String packagingUom;

    @NotBlank(message = "Wholesale UOM is required")
    private String wholesaleUom;

    @NotBlank(message = "Storage Condition is required")
    private String storageCondition;

    @NotNull(message = "Reorder Level is required")
    private Integer reorderLevel;


    @NotBlank(message = "Location in Warehouse is required")
    private String locationInWarehouse;

    @NotNull(message = "Price Offer is required")
    private BigDecimal priceOffer;

    @NotNull(message = "Actual Price is required")
    private BigDecimal actualPrice;

    @NotBlank(message = "Additional Info is required")
    private String additionalInfo;
    private Boolean inStockOnly;
    private Integer initialQuantity;
    // ================= Relationships =================

    @NotNull(message = "Category is required")
    private Long categoryId;

    @NotNull(message = "Subcategory is required")
    private Long subCategoriesId;

    @NotNull(message = "Dosage is required")
    private Long dosageId;

    @NotEmpty(message = "Please select at least one manufacturer")
    private List<Long> manufacturersId;


   // @NotNull(message = "Photo file is required")
    private MultipartFile photoFile;
}
