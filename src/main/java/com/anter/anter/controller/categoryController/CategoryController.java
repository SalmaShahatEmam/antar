package com.anter.anter.controller.categoryController;

import com.anter.anter.config.jwt.TokenHandler;
import com.anter.anter.dto.category.CategoryDto;
import com.anter.anter.dto.response.CustomPageResponse;
import com.anter.anter.dto.user.messageModel.MessageToAll;
import com.anter.anter.model.users.User;
import com.anter.anter.service.categoryService.CategoryService;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtParser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/category")
public class CategoryController {
    @Autowired
    private CategoryService categoryService;

    @Autowired
    private TokenHandler tokenHandler;
    @GetMapping("/get_category_with_sub")
    public ResponseEntity<Map<String, List<CategoryDto>>> getCategoriesWithAll(@RequestHeader("Authorization") String tokenHeader){
        String role = tokenHandler.getAccountType(tokenHeader.replace("Bearer ", ""));
        return ResponseEntity.ok(Map.of("Categories",categoryService.geCategory(role)));
    }
    @PostMapping("/add_category")
    public ResponseEntity<MessageToAll> addCategory(@RequestBody CategoryDto categoryDto){
        return ResponseEntity.ok(categoryService.saveCategory(categoryDto));
    }
    @GetMapping("/get_category")
    public ResponseEntity<Map<String ,List<CategoryDto>>> getCategoryOnly(@RequestHeader("Authorization") String tokenHeader){
        String role = tokenHandler.getAccountType(tokenHeader.replace("Bearer ", ""));

        return ResponseEntity.ok(Map.of("Categories",categoryService.getCategoryOnly(role)));
    }
    @GetMapping("/get_category_with_sub_by_id/{id}")
    public ResponseEntity<Map<String,CategoryDto>> getCategoriesWithAll(@PathVariable Long id,@RequestHeader("Authorization") String tokenHeader){
        String role = tokenHandler.getAccountType(tokenHeader.replace("Bearer ", ""));

        return  ResponseEntity.ok(Map.of("Category",categoryService.geCategory(id,role)));
    }
    @GetMapping("/get_category_by_id/{id}/products")
    public ResponseEntity<Map<String,CustomPageResponse<CategoryDto>>> getCategoriesWithProducts
            (@PathVariable Long id, @RequestParam(defaultValue = "0") int num,
             @RequestParam(defaultValue = "2") int productSize, @RequestHeader("Authorization")String tokenHeader){
        String token = tokenHeader.replace("Bearer ", "");
        String role = tokenHandler.getAccountType(token);
        return ResponseEntity.ok(Map.of("CategoryWithProducts",
                categoryService.getCategoryWithProducts(id,num,productSize,role)));
    }


}
