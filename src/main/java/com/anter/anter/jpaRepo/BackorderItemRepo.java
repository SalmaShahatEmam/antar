package com.anter.anter.jpaRepo;

import com.anter.anter.model.order.BackorderItem;
import com.anter.anter.model.order.SalesOrder;
import com.anter.anter.model.order.enums.BackorderStatus;
import com.anter.anter.model.products.ProductBatch;
import com.anter.anter.model.products.Products;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.*;
@Repository
public interface BackorderItemRepo extends JpaRepository<BackorderItem, Long> {
    List<BackorderItem> findByStatusOrderByCreatedAtAsc(BackorderStatus status);
    List<BackorderItem> findByProductAndProductBatch(Products product, ProductBatch productBatch);

    List<BackorderItem> findByProductAndStatusOrderByCreatedAtAsc(Products product, BackorderStatus status);

    List<BackorderItem> findByProductBatchAndStatusOrderByCreatedAtAsc(ProductBatch batch, BackorderStatus status);

    List<BackorderItem> findByOrder(SalesOrder order);
    @Query("SELECT bo FROM BackorderItem bo WHERE bo.order.id = :orderId")
    List<BackorderItem> findByOrderId(Long orderId);
}
