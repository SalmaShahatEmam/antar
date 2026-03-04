package com.anter.anter.dto.category;

import com.anter.anter.dto.products.ProductsDto;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;
import java.util.*;
@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_EMPTY)
public class SubCategoriesDto implements Serializable {
    private Long id;
    private String categoryName;
    private Long categoryId;
    private List<ProductsDto> products;
}
