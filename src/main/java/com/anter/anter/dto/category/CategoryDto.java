package com.anter.anter.dto.category;

import com.anter.anter.dto.products.ProductsDto;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.util.List;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_EMPTY)
public class CategoryDto  implements Serializable {
    private Long id;
    private String categoryName;
    private List<SubCategoriesDto> subCategories;
    private List<ProductsDto> products;

}
