package com.anter.anter.mapper;

import com.anter.anter.config.helperGenericMapper.HelperMapper;
import com.anter.anter.dto.order.CartItemDto;
import com.anter.anter.dto.products.ProductDtoForm;
import com.anter.anter.dto.products.ProductsDto;
import com.anter.anter.model.products.Manufacturer;
import com.anter.anter.model.products.Products;
import com.anter.anter.model.elasicEntites.ProductDocument;
import com.anter.anter.model.elasicEntites.ProductFilter;
import org.mapstruct.*;
import org.mapstruct.factory.Mappers;

import java.util.*;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring", uses = {SubCategoryMapper.class, CategoryMapper.class,
        SupplierMapper.class,
        ManufacturerMapper.class,
        WarehouseMapper.class, DosageMapper.class, InventoryTransactionMapper.class,
        ProductBatchMapper.class, HelperMapper.class, ProductTraceabilityMapper.class,
        SaleOrderItemMapper.class, PhotoFileMapper.class})
public interface ProductMapper {
     ProductMapper INSTANCE = Mappers.getMapper(ProductMapper.class);
    @Named("toDtoOnly")
    @Mapping(target = "category", ignore = true)
    @Mapping(target = "productPhoto",ignore = true)
    @Mapping(target = "subCategories", source = "subCategories", qualifiedByName = "toSubCategoryDto")
    @Mapping(target = "manufacturers", source = "manufacturers", qualifiedByName = "toManufacturerDto")
    @Mapping(target = "dosage", source = "dosage", qualifiedByName = "toDosageDto")
    @Mapping(target = "productBatches", source = "productBatches", qualifiedByName = "toListProductBatchesDto")
    ProductsDto toDtoOnly(Products product);

    @Named("toDtoOnlyList")
    @IterableMapping(qualifiedByName = "toDtoOnly")
    List<ProductsDto> toDtoOnlyList(List<Products> productList);

    @Named("toCoreIgnoreRelations")
    @Mapping(target = "category", ignore = true)
    @Mapping(target = "subCategories", ignore = true)
    @Mapping(target = "manufacturers", ignore = true)
    @Mapping(target = "dosage", ignore = true)
    @Mapping(target = "productPhoto",ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "updatedBy", ignore = true)
    Products toCore(ProductsDto dto);

    @Named("toProductCoreForm")
    @Mapping(source = "categoryId", target = "category.id")
    @Mapping(source = "subCategoriesId", target = "subCategories.id")
    @Mapping(source = "manufacturersId", target = "manufacturers", qualifiedByName = "mapTomanufacturers")
    @Mapping(source = "dosageId", target = "dosage.id")
    @Mapping(target = "productPhoto",ignore = true)
    @Mapping(target = "productBatches" ,ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "updatedBy", ignore = true)
    Products toCoreForm(ProductDtoForm dto);
@Mapping(target = "category",ignore = true)
    ProductDocument toDocument(Products product);
@Mapping(target = "categoryName",ignore = true)
@Mapping(target = "dosageName",ignore = true)
ProductFilter toFilter(Products product);


    @Mapping(target = "id", ignore = true)
    @IterableMapping(qualifiedByName = "toProductCoreForm")
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    Products updateProductFromDto(ProductDtoForm dto, @MappingTarget Products entity);


    List<Products> toListCore(List<ProductsDto> dtoList);

    @Named("mapTomanufacturers")
    default List<Manufacturer> mapTomanufacturers(List<Long> ids) {
        return new HelperMapper().fromIds(ids, Manufacturer.class);
    }
    @AfterMapping
    default  void mapToManufacturersUpdate(ProductDtoForm dto,@MappingTarget Products products){
        if(dto.getManufacturersId()!=null){
            products.setManufacturers(mapTomanufacturers(dto.getManufacturersId()));
        }
    }



    default List<String> mapManufacturers(List<Manufacturer> manufacturers) {
        if (manufacturers == null) {
            return null;
        }
        return manufacturers.stream()
                .map(Manufacturer::getName) // Assuming Manufacturer has getManufacturerName()
                .collect(Collectors.toList());
    }
//    @AfterMapping
//    default void mapToWareHouseUpdate(ProductDtoForm dto,@MappingTarget Products products){
//        if(dto.getWarehousesId()!=null){
//            products.setWarehouses(mapTowarehouse(dto.getWarehousesId()));
//        }}
//
//        @AfterMapping
//    default void mapToSupplierUpdate(ProductDtoForm dto,@MappingTarget Products products){
//        if(dto.getPrefferedSuppliersId()!=null){
//            products.setPrefferedSuppliers(mapToSupplier(dto.getPrefferedSuppliersId()));
//        }
//    }

//    @Named("mapTowarehouse")
//    default List<Warehouse> mapTowarehouse(List<Long> ids) {
//        return new HelperMapper().fromIds(ids, Warehouse.class);
//    }
//
//    @Named("mapToSupplier")
//    default List<PrefferedSupplier> mapToSupplier(List<Long> ids) {
//        return new HelperMapper().fromIds(ids, PrefferedSupplier.class);
//    }


}
