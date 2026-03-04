package com.anter.anter.jpaRepo;

import com.anter.anter.model.order.ReserveProduct;
import com.anter.anter.model.products.ProductBatch;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.*;
@Repository
public interface ReserveProductRepo extends JpaRepository<ReserveProduct,Long> {
   List< ReserveProduct> findAllByProductBatch(ProductBatch batch);
}
