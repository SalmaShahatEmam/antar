package com.anter.anter.dto.order;

import com.anter.anter.dto.products.ProductBatchesDto;
import com.anter.anter.dto.products.ProductsDto;
import com.anter.anter.model.order.Cart;
import com.anter.anter.model.order.SalesOrder;
import com.anter.anter.model.order.enums.BackorderStatus;
import com.anter.anter.model.products.ProductBatch;
import com.anter.anter.model.products.Products;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class BackorderItemDto {

    private Long id;


    private CartDto cart; // optional


    private SalesOrderDto order; // when promoted to order


    private ProductsDto product;


    private ProductBatchesDto productBatch; // nullable

    private Integer quantity; // originally requested for backorder
    private Integer remainingQuantity; // still pending


    private String status; // PENDING, PARTIAL, FULFILLED, CANCELLED


}