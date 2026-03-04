package com.anter.anter.mapper;

import com.anter.anter.dto.category.CategoryDto;
import com.anter.anter.model.categories.Category;
import org.mapstruct.IterableMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.factory.Mappers;

import java.util.*;

@Mapper(componentModel = "spring", uses = { SubCategoryMapper.class, ProductLightMapper.class })
public interface CategoryMapper {

    @Named("toCategoryDtoWithSub")
    @Mapping(source = "subCategories", target = "subCategories", qualifiedByName = "toSubCategoryDtoList")
    @Mapping(target = "products", ignore = true)
    CategoryDto toDtoWithSub(Category category);

    @Named("toDtoWithProduct")
    @Mapping(target = "subCategories", ignore = true)
    @Mapping(source = "products", target = "products", qualifiedByName = "toDtoOnlyList")
    CategoryDto toDtoWithProduct(Category category);

    @Named("toMainCategory")
    @Mapping(target = "subCategories", ignore = true)
    @Mapping(target = "products", ignore = true)
    CategoryDto toDto(Category category);
    @Named("toMainCategoryOnly")
    @Mapping(target = "subCategories", ignore = true)
    @Mapping(target = "products", ignore = true)
    Category toCoreOnly(CategoryDto category);

    @Named("toCategoryCoreWithSub")
    @Mapping(source = "subCategories", target = "subCategories", qualifiedByName = "toSubCategoryListCore")
    @Mapping(target = "products", ignore = true)
    Category toCore(CategoryDto dto);

    @Named("toCategoryListWithSub")
    @IterableMapping(qualifiedByName = "toCategoryDtoWithSub")
    List<CategoryDto> toDtoListWithSub(List<Category> categories);

    @Named("toCategoryListWithProduct")
    @IterableMapping(qualifiedByName = "toDtoWithProduct")
    List<CategoryDto> toDtoListWithProduct(List<Category> categories);

    @Named("toMainCategoryList")
    @IterableMapping(qualifiedByName = "toMainCategory")
    List<CategoryDto> toDtoList(List<Category> categories);

    @Named("toCategoryCoreListWithSub")
    @IterableMapping(qualifiedByName = "toCategoryCoreWithSub")
    List<Category> toCoreList(List<CategoryDto> dtos);
}
