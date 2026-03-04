package com.anter.anter.dto.order;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CartItemDto {
    private Long id; // CartItem ID

    // Product Data (from Products entity) - For User Display
    private Long productId;
    private String productName;
    private String productGtin;
    private String productBarcode; // Added
    private String productImageUrl; // Added
    private String productBrandName; // Added
    private BigDecimal productUnitPrice; // Added (the base price from Products)
    private String productPackSize; // Added (from Products)
    private String productStrength; // Added (from Products)

    // ProductBatch Data (from ProductBatch entity) - For DSCSA/Traceability/Specific Unit Info
    private String productBatchSerialNumber;
    private String productBatchLotNumber;
    private LocalDate productBatchExpiryDate; // Will be formatted as String

    private Integer quantity; // Always 1 for serialized items in this model
    private BigDecimal pricePerUnit; // Price of THIS specific cart item (0 if unavailable in cart)
}