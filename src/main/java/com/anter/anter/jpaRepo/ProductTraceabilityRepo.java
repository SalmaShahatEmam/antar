package com.anter.anter.jpaRepo;

import com.anter.anter.model.products.ProductBatch;
import com.anter.anter.model.products.ProductTraceability;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductTraceabilityRepo extends JpaRepository<ProductTraceability,Long> {
//    @Modifying
//    @Query("update ProductTraceability  pb set pb.batch.id=:batchId where pb.id=:id")
//    void updateBatchId(@Param("batchId") Long batchId, @Param("id") Long id);

    List<ProductTraceability> findAllByProductBatch(ProductBatch productBatch);
    ProductTraceability findBySerialNumber(String serial);
}
