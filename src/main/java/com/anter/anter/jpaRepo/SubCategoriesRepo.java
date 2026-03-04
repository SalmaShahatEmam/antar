package com.anter.anter.jpaRepo;

import com.anter.anter.model.categories.Category;
import com.anter.anter.model.categories.SubCategories;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SubCategoriesRepo extends JpaRepository<SubCategories,Long>{
    SubCategories findByCategoryName(String categoryName);
}
