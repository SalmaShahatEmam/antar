package com.anter.anter.jpaRepo;

import com.anter.anter.model.categories.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoryRepo extends JpaRepository<Category ,Long> {
    Category findByCategoryName(String name);
}
