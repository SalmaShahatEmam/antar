package com.anter.anter.controller.productController;

import com.anter.anter.config.audit.AuditUtils;
import com.anter.anter.config.audit.AuditableListener;
import com.anter.anter.config.jwt.TokenHandler;
import com.anter.anter.dto.products.ProductDtoForm;
import com.anter.anter.dto.products.ProductsDto;
import com.anter.anter.dto.response.CustomPageResponse;
import com.anter.anter.dto.user.messageModel.MessageToAll;
import com.anter.anter.service.productService.ProductService;
import com.anter.anter.service.searchService.SearchService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.net.URI;
import java.util.*;

@RestController
@RequestMapping("/products")
public class ProductController {
    @Autowired
    private ProductService productService;
    @Autowired
    private TokenHandler tokenHandler;
    @Autowired
    private SearchService searchService;


    @GetMapping("/get_products")
    public ResponseEntity<Map<String, CustomPageResponse<ProductsDto>>> getAllProducts(
            @RequestHeader("Authorization") String tokenHeader,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "2") int productSize,
            @RequestParam(required = false) List<String> subCategory,
            @RequestParam(required = false) List<String> dosage,
            @RequestParam(required = false) Boolean inStock
    ) {
        String role = tokenHandler.getAccountType(tokenHeader.replace("Bearer ", ""));
        return ResponseEntity.ok
                (Map.of("products",
                        productService.getProducts(role, productSize, page,subCategory,dosage,inStock)));
    }
    @GetMapping("/best/seller/products")
    public ResponseEntity<Map<String,CustomPageResponse<ProductsDto>>> bestSeller(
            @RequestHeader("Authorization") String tokenHeader,   @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "2") int productSize, @RequestParam int sizeBestSeller){
        String role = tokenHandler.getAccountType(tokenHeader.replace("Bearer ", ""));
        return ResponseEntity.ok(Map.of("Best Seller",productService.bestSeller(role,page,productSize,sizeBestSeller)));
    }
    @GetMapping("/search")
    public ResponseEntity<Map<String, CustomPageResponse<ProductsDto>>> search(@RequestParam String keyWord,
            @RequestHeader("Authorization") String tokenHeader,
            @RequestParam(defaultValue = "0") int pageNumber, @RequestParam(defaultValue = "10") int productSize) {
        String role = tokenHandler.getAccountType(tokenHeader.replace("Bearer ", ""));
        return ResponseEntity.ok(Map.of("Results", searchService.searchProducts
                (keyWord,role, productSize,pageNumber)));
    }

    @GetMapping("/product/{id}")
    public ResponseEntity<Map<String, ProductsDto>> getProductById(@RequestHeader("Authorization")
                                                                   String tokenHeader,
                                                                   @PathVariable Long id) {
        String tokenParse = tokenHeader.substring(7);
        String role = tokenHandler.getAccountType(tokenParse);
        String email = tokenHandler.getEmail(tokenParse);
        return ResponseEntity.ok(Map.of("product", productService.getProductById(email,role, id)));
    }
    @PostMapping("/create_product")
    public ResponseEntity<MessageToAll> createProduct(@Validated @ModelAttribute ProductDtoForm productsDto){
        return ResponseEntity.created(URI.create("/products/create_product")).body(productService.createProduct(productsDto));
    }
    @PatchMapping("/update_product")
    public ResponseEntity<MessageToAll> updateProduct(@RequestBody ProductDtoForm productDtoForm){
        return  ResponseEntity.created(URI.create("/products/update_product")
        ).body(productService.updateProduct(productDtoForm));
    }
    @DeleteMapping("/delete_product/{id}")
    public ResponseEntity<MessageToAll> deleteProduct(@PathVariable Long id){
        return ResponseEntity.ok(productService.deleteById(id));
    }
    @PatchMapping("/update_best_seller/{name}")
    public ResponseEntity<MessageToAll> updateBestSeller (
            @RequestParam Boolean isShow,@PathVariable String name) throws IOException {

        return ResponseEntity.ok( productService.updateBestSeller(name,isShow));
    }
}
