package com.anter.anter.controller.subConttoller;

import com.anter.anter.config.jwt.TokenHandler;
import com.anter.anter.dto.category.CategoryDto;
import com.anter.anter.dto.category.SubCategoriesDto;
import com.anter.anter.dto.response.CustomPageResponse;
import com.anter.anter.dto.user.messageModel.MessageToAll;
import com.anter.anter.service.subCategoryService.SubCategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;
@RestController
@RequestMapping("/sub_category")
public class SubController {

    @Autowired
    private SubCategoryService service;
 @Autowired
 private TokenHandler tokenHandler;
 @GetMapping("/get_sub_category")
    public ResponseEntity<Map<String,List< SubCategoriesDto>>>
    getSubCategory(@RequestHeader("Authorization") String tokenHeader){
        String role = tokenHandler.getAccountType(tokenHeader.replace("Bearer ", ""));
        return ResponseEntity.ok(Map.of("subCategory",service.getSubCategory(role)));
    }
@GetMapping("/get_sub_category_by_id/{id}")
    public ResponseEntity<Map<String , CustomPageResponse<SubCategoriesDto>>> getSubCategoryById(@PathVariable Long id
, @RequestHeader("Authorization") String tokenHeader, @RequestParam int page, @RequestParam int productSize){
    String role = tokenHandler.getAccountType(tokenHeader.replace("Bearer ", ""));
return ResponseEntity.ok(Map.of("subCategory",service.getSubCategoryById(id,role,page,productSize)));

}
    @PostMapping("/add_sub_category")
    public ResponseEntity<MessageToAll> addSubCategory(@RequestBody SubCategoriesDto categoryDto){
        return ResponseEntity.ok(service.saveCategory(categoryDto));
    }

}
