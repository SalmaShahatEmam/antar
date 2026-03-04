package com.anter.anter.service.searchService;

import com.anter.anter.dto.products.ProductsDto;
import com.anter.anter.dto.response.CustomPageResponse;

import java.util.*;
public interface SearchService {
    public CustomPageResponse<ProductsDto> searchProducts(String keyword, String role, int productSize, int pageNumber);

    public List<ProductsDto> filterProducts( List<String> subCategory, List<String> dosage,   Boolean inStockOnly);
}
