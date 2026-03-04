package com.anter.anter.service.categoryService.impl;

import com.anter.anter.dto.category.CategoryDto;
import com.anter.anter.dto.response.CustomPageResponse;
import com.anter.anter.dto.user.messageModel.MessageToAll;
import com.anter.anter.mapper.CategoryMapper;
import com.anter.anter.mapper.ProductMapper;
import com.anter.anter.model.categories.Category;
import com.anter.anter.model.products.Products;
import com.anter.anter.jpaRepo.CategoryRepo;
import com.anter.anter.jpaRepo.ProductsRepo;
import com.anter.anter.service.categoryService.CategoryService;
import com.anter.anter.service.roleService.strategyProduct.ProductRoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class CategoryServiceImpl implements CategoryService {

    @Autowired
    private CategoryRepo categoryRepo;
    @Autowired
    private CategoryMapper categoryMapper;
    @Autowired
    private ProductsRepo productsRepo;
    @Autowired
    private ProductMapper productMapper;
    @Autowired
    private ProductRoleService productRoleService;

    @Override
    public List<CategoryDto> geCategory(String role) {
        try {
            List<Category> categoriesList=new ArrayList<>();
            List<Category> categories = categoryRepo.findAll();
            if(role.equals("RETAIL_STORE")){
                for(Category category:categories){
                 if(category.getCategoryName().equals("RX"))continue;
                 categoriesList.add(category);
                }
            return categoryMapper.toDtoListWithSub(categoriesList);
            }else{
                return categoryMapper.toDtoListWithSub(categories);
            }
        }catch (RuntimeException e){
            throw new RuntimeException(e.getMessage());
        }
    }


    @Override
    public List<CategoryDto> getCategoryOnly(String role) {
        try{
            List<Category> categoriesList=new ArrayList<>();
            List<Category> categories = categoryRepo.findAll();
            if(role.equals("RETAIL_STORE")){
                for(Category category:categories){
                    if(category.getCategoryName().equals("RX"))continue;
                    categoriesList.add(category);
                }
                List<CategoryDto> categoryDtos =  categoryMapper.toDtoList(categoriesList);
                return categoryDtos;
            }else{
                List<CategoryDto> categoryDtos =  categoryMapper.toDtoList(categories);
                return categoryDtos;
            }


    }catch (RuntimeException e){
            throw new RuntimeException(e.getMessage());
        }
    }

    @Override
    public CategoryDto geCategory(Long id,String role) {

            Category category = categoryRepo.findById(id).orElseThrow(() -> new RuntimeException("don\'t find category"));
            if(role.equals("RETAIL_STORE")){
                if(category.getCategoryName().equals("RX")){
                    throw new RuntimeException("User don\'t have access of RX category");
                }
            }

            return categoryMapper.toDtoWithSub(category);
        }


    @Override
    public CustomPageResponse<CategoryDto> getCategoryWithProducts
            (Long id, int page, int productSize, String role) {

            Category category = categoryRepo.findById(id)
                    .orElseThrow(() -> new RuntimeException("Don't find category"));

            Page<Products> productsPage = productsRepo.findByCategoryId(
                    id,
                    PageRequest.of(page, productSize)
            );

            List<Products> filteredProducts = productRoleService.filter(role, productsPage.getContent());
                  if(filteredProducts.isEmpty())throw new RuntimeException("user don't have access of this products");
            Category filteredCategory = new Category();
            filteredCategory.setId(category.getId());
            filteredCategory.setCategoryName(category.getCategoryName());
            filteredCategory.setProducts(filteredProducts);
             List<Category> categories = new ArrayList<>();
             categories.add(filteredCategory);
            List<CategoryDto> categoryDtoList = categoryMapper.toDtoListWithProduct(categories);

            Page<CategoryDto> filteredPage = new PageImpl<>(
                    categoryDtoList,
                    PageRequest.of(page, productSize),
                    productsPage.getTotalElements()
            );

            return new CustomPageResponse(filteredPage,categoryDtoList);

    }

    @Override
    public MessageToAll saveCategory(CategoryDto categoryDto) {
       Category categoryMain =     categoryRepo.findByCategoryName(categoryDto.getCategoryName());
       if(categoryMain!=null){
           throw  new RuntimeException("Found same category");
       }try{
       Category category =      categoryMapper.toCoreOnly(categoryDto);
            categoryRepo.save(category);
            return new MessageToAll<>("Saved category"+categoryDto.getCategoryName());
        }catch (Exception e){
            throw  new RuntimeException("Don\'t saved category");
        }
    }
}



