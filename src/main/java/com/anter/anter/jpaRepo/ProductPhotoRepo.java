package com.anter.anter.jpaRepo;

import com.anter.anter.model.products.ProductPhoto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductPhotoRepo extends JpaRepository<ProductPhoto,Long> {
    ProductPhoto findByProduct_Id(Long id);
}
