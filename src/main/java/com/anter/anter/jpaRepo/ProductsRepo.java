package com.anter.anter.jpaRepo;

import com.anter.anter.model.products.Products;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.*;
@Repository
public interface ProductsRepo extends JpaRepository<Products,Long> {
    @Query("SELECT p FROM Products p WHERE p.category.id = :categoryId")
    Page<Products> findByCategoryId(@Param("categoryId") Long categoryId, Pageable pageable);
    @Query("SELECT p from  Products p WHERE p.subCategories.id=:subCategoryId")
    Page<Products> findBySubCategoriesId(@Param("subCategoryId") Long subCategoryId,Pageable pageable);
    @Query("SELECT COUNT(p) FROM Products p WHERE p.category.id = :categoryId")
    int countByCategoryId(@Param("categoryId") Long categoryId);

    Page<Products> findAllByIdIn(List<Long> ids,Pageable pageable);




}
