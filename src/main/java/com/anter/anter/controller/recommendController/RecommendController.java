package com.anter.anter.controller.recommendController;

import com.anter.anter.config.jwt.TokenHandler;
import com.anter.anter.dto.products.ProductsDto;
import com.anter.anter.dto.response.CustomPageResponse;
import com.anter.anter.service.productService.ProductService;
import com.anter.anter.service.recommendService.RecommendService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/recommended")
public class RecommendController {
    @Autowired
    private ProductService productService;
    @Autowired
    private TokenHandler tokenHandler;

    @GetMapping("/user/recommendations")
    public ResponseEntity<Map<String, CustomPageResponse<ProductsDto>>>
    getUserRecommendations(@RequestHeader("Authorization")
                           String tokenHeader, @RequestParam(defaultValue = "0") int pageNumber,
                           @RequestParam(defaultValue = "10") int productSize) {
        String tokenParse = tokenHeader.substring(7);
        String role = tokenHandler.getAccountType(tokenParse);
        String email = tokenHandler.getEmail(tokenParse);
        return ResponseEntity.ok(Map.of("Recommended products for user",
                productService.getRecommendedProductsForUserS(email, role, productSize, pageNumber)));
    }
    @GetMapping("/products/recommendations")
    public ResponseEntity<Map<String, CustomPageResponse<ProductsDto>>>
    getProductsRecommendations(@RequestHeader("Authorization")
                           String tokenHeader, @RequestParam(defaultValue = "0") int pageNumber,
                           @RequestParam(defaultValue = "10") int productSize,@RequestParam Long productId,@RequestParam String subCategory) {
        String tokenParse = tokenHeader.substring(7);
        String role = tokenHandler.getAccountType(tokenParse);
        return ResponseEntity.ok(Map.of("Recommended products",
                productService.getRecommendedProductsS( subCategory,productId,role,productSize,pageNumber)));
    }
}
