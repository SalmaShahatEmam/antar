package com.anter.anter.service.subCategoryService.impl;

import com.anter.anter.dto.category.SubCategoriesDto;
import com.anter.anter.dto.response.CustomPageResponse;
import com.anter.anter.dto.user.messageModel.MessageToAll;
import com.anter.anter.mapper.SubCategoryMapper;
import com.anter.anter.model.categories.SubCategories;
import com.anter.anter.model.products.Products;
import com.anter.anter.jpaRepo.ProductsRepo;
import com.anter.anter.jpaRepo.SubCategoriesRepo;
import com.anter.anter.service.roleService.strategyProduct.ProductRoleService;
import com.anter.anter.service.subCategoryService.SubCategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class SubCategoryServiceImpl implements SubCategoryService{
    @Autowired
    private SubCategoriesRepo subCategoriesRepo;
@Autowired
private SubCategoryMapper subCategoryMapper;
@Autowired
private ProductsRepo productsRepo;
@Autowired
private ProductRoleService productRoleService;
    @Override
    public List<SubCategoriesDto> getSubCategory(String role) {
     List<SubCategories> subCategories =    subCategoriesRepo.findAll();
     List<SubCategories> subCategoriesList = new ArrayList<>();
        if(role.equals("RETAIL_STORE")){
            for(SubCategories subCategory:subCategories){
             if(subCategory.getCategory().getCategoryName().equals("RX"))continue;
             subCategoriesList.add(subCategory);
         }
            return subCategoryMapper.toDtoList(subCategoriesList);
     }
     return subCategoryMapper.toDtoList(subCategories);
    }

    @Override
    public CustomPageResponse<SubCategoriesDto>
    getSubCategoryById(Long id, String role, int page, int productSize) {
        SubCategories subCategories =
                subCategoriesRepo.findById(id).orElseThrow(() -> new RuntimeException("Don\'t find category"));
        Page<Products> productsPage = productsRepo.findBySubCategoriesId(id,PageRequest.of(page,productSize));
        List<Products> filteredProducts = productRoleService.filter(role, productsPage.getContent());
        if(filteredProducts.isEmpty())throw new RuntimeException("user don't have access of this products");

        SubCategories subCategory = new SubCategories();
        if(role.equals("RETAIL_STORE")){
            if(!subCategories.getCategory().getCategoryName().equals("RX")){
                subCategory.setProducts(filteredProducts);
                subCategory.setId(subCategories.getId());
                subCategory.setCategoryName(subCategories.getCategoryName());
                subCategory.setCategory(subCategories.getCategory());
            }else{
                throw new RuntimeException("User have not access of category");
            }

          SubCategoriesDto subCategoriesDto =    subCategoryMapper.toDtoWithProducts(subCategory);
            List<SubCategoriesDto> subCategoriesDtoList = new ArrayList<>();
            subCategoriesDtoList.add(subCategoriesDto);
            return new CustomPageResponse(productsPage,subCategoriesDtoList);
        }
        subCategory.setProducts(filteredProducts);
        subCategory.setId(subCategories.getId());
        subCategory.setCategoryName(subCategories.getCategoryName());
        subCategory.setCategory(subCategories.getCategory());
        SubCategoriesDto subCategoriesDto =    subCategoryMapper.toDtoWithProducts(subCategory);
        List<SubCategoriesDto> subCategoriesDtoList = new ArrayList<>();
        subCategoriesDtoList.add(subCategoriesDto);
        return new CustomPageResponse(productsPage,subCategoriesDtoList);
    }

    @Override
    public MessageToAll saveCategory(SubCategoriesDto categoryDto) {
        SubCategories categoryMain =     subCategoriesRepo.findByCategoryName(categoryDto.getCategoryName());
        if(categoryMain!=null){
            throw  new RuntimeException("Found same sub category");
        }try{
            SubCategories category =      subCategoryMapper.toCore(categoryDto);
            subCategoriesRepo.save(category);
            return new MessageToAll<>("Saved sub category"+categoryDto.getCategoryName());
        }catch (Exception e){
            throw  new RuntimeException("Don\'t saved sub category");
        }
    }

}
