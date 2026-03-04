package com.anter.anter.jpaRepo;

import com.anter.anter.model.addresses.ShippingAddress;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ShippingAddressRepo extends JpaRepository<ShippingAddress,Long> {
   Optional<ShippingAddress> findByNameAndAccount_AccountId(String name,Long id);
}
