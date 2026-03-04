package com.anter.anter.mapper;

import com.anter.anter.dto.order.CartItemDto;
import com.anter.anter.model.order.CartItem;
import com.anter.anter.model.products.ProductBatch;
import com.anter.anter.model.products.ProductLifecycleEventType;
import com.anter.anter.model.products.Products;
import org.mapstruct.Context;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.factory.Mappers;
import org.springframework.beans.factory.annotation.Autowired;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;

@Mapper(componentModel = "spring", uses = {ProductMapper.class, ProductBatchMapper.class}) // (CIM1)
public abstract class CartItemMapper { // (CIM2) Abstract class allows @Autowired
@Mapping(target = "productId",source = "product.id")
@Mapping(target = "productName",source = "product.itemName")
@Mapping(target = "productGtin",source = "product.gtin")
@Mapping(target = "productBarcode",source = "product.barcode")
@Mapping(target = "productImageUrl",source = "product.productPhoto.photoFile.photoPath")
@Mapping(target = "productBrandName",source = "product.brandName")
@Mapping(target = "productUnitPrice",source = "product.unitPrice")
@Mapping(target = "productPackSize",source = "product.packSize")
@Mapping(target = "productStrength",source = "product.strength")
@Mapping(target = "productBatchSerialNumber",source = "productBatch.serialNumber")
@Mapping(target = "productBatchLotNumber",source = "productBatch.lotNumber")
@Mapping(target = "productBatchExpiryDate",source = "productBatch.expiryDate")
 public abstract CartItemDto toDto(CartItem cartItem, @Context ProductLifecycleEventType latestProductBatchEventType, @Context boolean isExpired);


//    @Mapping(target = "id", source = "cartItem.id")
//    // Note: Most fields for CartItemDto are complex and handled by custom logic below or delegates
//    public CartItemDto toCartItemDto(CartItem cartItem, ProductLifecycleEventType latestProductBatchEventType, boolean isExpired) {
//        CartItemDto dto = new CartItemDto();
//        dto.setId(cartItem.getId()); // Set CartItem's ID
//
//        // Delegate to ProductMapper for Product-specific fields
//        if (cartItem.getProductBatch() != null && cartItem.getProductBatch().getProduct() != null) {
//            ProductMapper.INSTANCE.updateCartItemDtoFromProduct(cartItem.getProductBatch().getProduct(), dto); // (CIM4)
//        }
//
//        if (cartItem.getProductBatch() != null) {
//            ProductBatchMapper.INSTANCEBatch.updateCartItemDtoFromProductBatch(cartItem.getProductBatch(), dto); // (CIM5)
//        }
//        dto.setQuantity(cartItem.getQuantity());
//
//        BigDecimal itemPriceForCalculation = dto.getProductUnitPrice();
//        String itemStatusInCart = "Available";
//
//        if (isExpired) {
//            itemPriceForCalculation = BigDecimal.ZERO;
//            itemStatusInCart = "Unavailable - Expired";
//        } else if (latestProductBatchEventType != null) {
//            if (latestProductBatchEventType != ProductLifecycleEventType.ADDED_TO_CART &&
//                    latestProductBatchEventType != ProductLifecycleEventType.PICKED_FOR_ORDER) {
//                itemPriceForCalculation = BigDecimal.ZERO;
//                itemStatusInCart = "Unavailable - " + latestProductBatchEventType.name().replace("_", " ");
//            }
//        } else {
//            itemPriceForCalculation = BigDecimal.ZERO;
//            itemStatusInCart = "Unavailable - Status Unknown";
//        }
//
//        dto.setPrice(itemPriceForCalculation);
//        dto.setItemStatusInCart(itemStatusInCart);
//
//        return dto;
//    }
}
