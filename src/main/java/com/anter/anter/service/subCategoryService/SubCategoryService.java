package com.anter.anter.service.subCategoryService;

import com.anter.anter.dto.category.SubCategoriesDto;
import com.anter.anter.dto.response.CustomPageResponse;
import com.anter.anter.dto.user.messageModel.MessageToAll;

import java.util.*;
public interface SubCategoryService {

    List<SubCategoriesDto> getSubCategory(String role);

   CustomPageResponse<SubCategoriesDto> getSubCategoryById(Long id, String role, int page, int productSize);

    MessageToAll saveCategory(SubCategoriesDto categoryDto);
}
