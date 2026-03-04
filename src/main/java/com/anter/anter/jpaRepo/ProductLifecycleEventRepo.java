package com.anter.anter.jpaRepo;

import com.anter.anter.model.products.ProductBatch;
import com.anter.anter.model.products.ProductLifecycleEvent;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;
@Repository
public interface ProductLifecycleEventRepo extends JpaRepository<ProductLifecycleEvent,Long> {
    @Query(value = "SELECT * FROM product_lifecycle_event WHERE product_batch_id = :productBatchId" +
            " ORDER BY event_timestamp DESC LIMIT 1", nativeQuery = true)
    Optional<ProductLifecycleEvent> findLatestEventByProductBatchNative(@Param("productBatchId") Long productBatchId);
}
