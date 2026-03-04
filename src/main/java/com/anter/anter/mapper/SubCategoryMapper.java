package com.anter.anter.mapper;

import com.anter.anter.dto.category.SubCategoriesDto;
import com.anter.anter.model.categories.SubCategories;
import org.mapstruct.IterableMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;

import java.util.*;

@Mapper(componentModel = "spring", uses = { ProductLightMapper.class })
public interface SubCategoryMapper {
    @Named("toSubCategoryDto")
    @Mapping(target = "products", ignore = true)
    @Mapping(source = "category.id", target = "categoryId")
    SubCategoriesDto toDto(SubCategories subCategory);

    @Named("toSubCategoryDtoWithProducts")
    @Mapping(source = "products", target = "products", qualifiedByName = "toDtoOnlyList")
    @Mapping(source = "category.id", target = "categoryId")
    SubCategoriesDto toDtoWithProducts(SubCategories subCategory);

    @Named("toSubCategory")
    @Mapping(target = "products", ignore = true)
    @Mapping(source = "categoryId", target = "category.id")
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "updatedBy", ignore = true)
    SubCategories toCore(SubCategoriesDto dto);



    @Named("toSubCategoryDtoList")
    @IterableMapping(qualifiedByName = "toSubCategoryDto")
    List<SubCategoriesDto> toDtoList(List<SubCategories> subCategoryList);

    @Named("toSubCategoryDtoListWithProducts")
    @IterableMapping(qualifiedByName = "toSubCategoryDtoWithProducts")
    List<SubCategoriesDto> toDtoListWithProducts(List<SubCategories> subCategoryList);

    @Named("toSubCategoryListCore")
    @IterableMapping(qualifiedByName = "toSubCategory")
    List<SubCategories> toCoreList(List<SubCategoriesDto> dtoList);
}
