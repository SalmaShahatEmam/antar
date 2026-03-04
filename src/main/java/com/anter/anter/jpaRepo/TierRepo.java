package com.anter.anter.jpaRepo;

import com.anter.anter.model.users.Tier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TierRepo extends JpaRepository<Tier,Long> {
    Tier findByTierType (String tierType);
}
