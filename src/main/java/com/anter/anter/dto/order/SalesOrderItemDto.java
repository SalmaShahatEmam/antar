package com.anter.anter.dto.order;

import com.anter.anter.dto.products.ProductBatchesDto;
import com.anter.anter.dto.products.ProductsDto;
import com.anter.anter.model.order.SalesOrder;
import com.anter.anter.model.products.Products;
import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_EMPTY)
public class SalesOrderItemDto implements Serializable {

    private Long id;
    private ProductBatchesDto productBatch;
    private ProductsDto productsDto;
    private Integer quantity;
    private BigDecimal unitPrice;
    private BigDecimal totalPrice;
}
