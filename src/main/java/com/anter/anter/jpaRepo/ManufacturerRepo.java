package com.anter.anter.jpaRepo;

import com.anter.anter.model.products.Manufacturer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ManufacturerRepo extends JpaRepository<Manufacturer,Long> {
    Optional<Manufacturer> findByName(String name);
}
