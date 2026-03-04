package com.anter.anter.dto.products;


import com.anter.anter.dto.category.CategoryDto;
import com.anter.anter.dto.category.SubCategoriesDto;
import com.anter.anter.dto.images.ProductPhotoDto;
import com.anter.anter.dto.order.SalesOrderItemDto;
import com.anter.anter.dto.products.productEventDto.ProductTraceabilityDto;
import com.anter.anter.model.products.ProductPhoto;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.web.multipart.MultipartFile;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_EMPTY)
public class ProductsDto implements Serializable {

    private Long id;
    private String itemName;
    private String ndcCode;
    private String barcode;
    private Integer stockLevel;
    private String brandGeneric;
    private String brandName;
    private String otcPrescription;
    private String strength;
    private String packSize;
    private String companyPrefix; // الجزء الأول من GTIN (مثل 0123456)
    private String itemReference; // الجزء الثاني من GTIN (مثل 7890123)
    private BigDecimal unitPrice;
    private String packagingUom;
    private String wholesaleUom;
    private String storageCondition;
    private Integer reorderLevel;
    private Integer initialQuantity;
    private String lotNumber;
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate expiryDate;
    private String locationInWarehouse;
    private BigDecimal priceOffer;
    private BigDecimal actualPrice;
    private String additionalInfo;
    private Boolean inStockOnly;
    // ================= Relationships =================
    private CategoryDto category;

    private SubCategoriesDto subCategories;



    private DosageDto dosage;
    ///////////////////////many to many/////////////

    private List<ManufacturerDto> manufacturers;

//    private List<PrefferredSupplierDto> prefferedSuppliers;
//    private List<WarehouseDto> warehouses;
    //===================one to one =======================
    private ProductPhotoDto productPhoto;
    //===================one to many =======================
    private List<ProductBatchesDto> productBatches;
    List<ProductTraceabilityDto> productTraceabilities;
    List<SalesOrderItemDto> saleOrderItems;
}
