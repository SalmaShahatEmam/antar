package com.anter.anter.jpaRepo;

import com.anter.anter.model.order.SaleOrderItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SalesOrderItemRepo extends JpaRepository<SaleOrderItem,Long> {
}
