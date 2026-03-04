package com.anter.anter.jpaRepo;

import com.anter.anter.model.products.Pallets;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PalletRepo extends JpaRepository<Pallets,Long> {
    Optional<Pallets> findBySscc(String sscc);
}
