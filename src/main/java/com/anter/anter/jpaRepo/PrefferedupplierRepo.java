package com.anter.anter.jpaRepo;

import com.anter.anter.model.products.PrefferedSupplier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PrefferedupplierRepo extends JpaRepository<PrefferedSupplier,Long> {
    Optional<PrefferedSupplier> findByEmail(String email);
    Optional<PrefferedSupplier> findByDunsNumber(String duns);
}
