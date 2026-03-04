package com.anter.anter.jpaRepo;

import com.anter.anter.model.addresses.AddressDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@EnableJpaRepositories
public interface AdditionalAddressesRepo extends JpaRepository<AddressDetails,Long> {
   Optional<AddressDetails> findByNameAndAccount_AccountId(String name,Long id);
}
