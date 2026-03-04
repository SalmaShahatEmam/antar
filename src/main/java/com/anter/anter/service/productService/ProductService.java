package com.anter.anter.service.productService;

import com.anter.anter.dto.products.ProductDtoForm;
import com.anter.anter.dto.products.ProductsDto;
import com.anter.anter.dto.response.CustomPageResponse;
import com.anter.anter.dto.user.messageModel.MessageToAll;
import jakarta.mail.Message;
import org.springframework.http.ResponseEntity;

import java.io.IOException;
import java.util.List;
import java.util.Map;

public interface ProductService {
    CustomPageResponse<ProductsDto> getProducts(String role, int productSize, int page, List<String> subCategory, List<String> dosage, Boolean inStockOnly);

    ProductsDto getProductById(String email,String role, Long id);

    MessageToAll createProduct(ProductDtoForm productsDto);

    MessageToAll updateProduct(ProductDtoForm productDtoForm);

    MessageToAll deleteById(Long id);

    CustomPageResponse<ProductsDto> bestSeller(String role, int page, int productSize,int sizeBestSeller);

    MessageToAll updateBestSeller(String name, Boolean isShow) throws IOException;

     CustomPageResponse<ProductsDto> getRecommendedProductsForUserS(String email,String role, int productSize, int pageNumber);

    CustomPageResponse<ProductsDto> getRecommendedProductsS(String subCategory,Long productId,String role, int productSize, int pageNumber);
}
