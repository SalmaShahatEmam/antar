package com.anter.anter.jpaRepo;

import com.anter.anter.model.products.Warehouse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface WarehouseRepo extends JpaRepository<Warehouse,Long> {
Optional<Warehouse> findByName(String name);
}
