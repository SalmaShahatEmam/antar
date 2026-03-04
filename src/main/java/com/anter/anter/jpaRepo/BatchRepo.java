package com.anter.anter.jpaRepo;

import com.anter.anter.model.products.Batch;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
@Repository
public interface BatchRepo extends JpaRepository<Batch,Long> {
    Optional<Batch> findByLotNumber(String lotNumber);
}
