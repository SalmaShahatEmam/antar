package com.anter.anter.jpaRepo;

import com.anter.anter.model.order.SalesOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SalesOrderRepo extends JpaRepository<SalesOrder,Long> {
}
