package com.anter.anter.service.categoryService;

import com.anter.anter.dto.category.CategoryDto;
import com.anter.anter.dto.response.CustomPageResponse;
import com.anter.anter.dto.user.messageModel.MessageToAll;
import com.anter.anter.model.categories.Category;
import java.util.*;
public interface CategoryService {

    List<CategoryDto> geCategory(String role);

    List<CategoryDto> getCategoryOnly(String role);

    CategoryDto geCategory(Long id,String role);

    CustomPageResponse<CategoryDto> getCategoryWithProducts(Long id, int num, int productSize,String role);

    MessageToAll saveCategory(CategoryDto categoryDto);
}
