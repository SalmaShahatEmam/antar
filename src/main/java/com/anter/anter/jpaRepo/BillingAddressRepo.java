package com.anter.anter.jpaRepo;

import com.anter.anter.model.addresses.BillingAddress;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface BillingAddressRepo extends JpaRepository<BillingAddress,Long> {
  Optional<BillingAddress> findByNameAndAccount_AccountId(String name,Long id);
}
