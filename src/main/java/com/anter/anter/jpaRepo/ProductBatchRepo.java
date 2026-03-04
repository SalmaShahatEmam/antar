package com.anter.anter.jpaRepo;

import com.anter.anter.model.products.ProductBatch;
import com.anter.anter.model.products.ProductLifecycleEventType;
import com.anter.anter.model.products.Products;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface ProductBatchRepo extends JpaRepository<ProductBatch,Long> {
   @Modifying
    @Query("update ProductBatch  pb set pb.batch.id=:batchId where pb.id=:id")
    void updateProductBatchId(@Param("batchId") Long batchId,@Param("id") Long id);

    Optional<ProductBatch> findTopByProduct_IdOrderByCreatedAtAsc(Long productId);

    Optional<ProductBatch> findBySerialNumber(String serialNumber);

 @Query("SELECT pb FROM ProductBatch pb " +
         "JOIN pb.lifecycleEvents ple " +
         "WHERE pb.product = :product " +
         "AND pb.quantity > 0 " +
         "AND pb.expiryDate > :currentDate " +
         "AND ple.eventTimestamp = (" +
         "    SELECT MAX(ple2.eventTimestamp) " +
         "    FROM ProductLifecycleEvent ple2 " +
         "    WHERE ple2.productBatch = pb" +
         ") " +
         "AND pb.lastInventoryType IN (" +
         "    'RECEIVED_IN_WAREHOUSE', " +
         "    'REMOVED_FROM_CART', " +
         "    'RETURNED_TO_WAREHOUSE') " +
         "ORDER BY pb.expiryDate ASC, ple.eventTimestamp ASC")
 List<ProductBatch> findAvailableProductBatchesForAddToCart(
         @Param("product") Products product,
         @Param("currentDate") LocalDate currentDate);
 @EntityGraph(attributePaths = {"transactionStatements"})
 Optional<ProductBatch> findById(Long id);
 @Query("SELECT SUM(pb.quantity) FROM ProductBatch pb WHERE pb.product = :product AND pb.expiryDate > :currentDate")
 Integer sumQuantitiesByProduct(@Param("product") Products product, @Param("currentDate") LocalDate currentDate);
}
