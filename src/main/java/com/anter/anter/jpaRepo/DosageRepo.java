package com.anter.anter.jpaRepo;

import com.anter.anter.model.products.Dosage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface DosageRepo extends JpaRepository<Dosage,Long> {
    Optional<Dosage> findByDosageName(String name);
}
