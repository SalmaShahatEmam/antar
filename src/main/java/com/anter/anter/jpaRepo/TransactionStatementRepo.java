package com.anter.anter.jpaRepo;

import com.anter.anter.model.products.ProductBatch;
import com.anter.anter.model.products.TransactionStatement;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
public interface TransactionStatementRepo extends JpaRepository<TransactionStatement,Long> {
    List<TransactionStatement> findAllByProductBatch(ProductBatch productBatch);
}
