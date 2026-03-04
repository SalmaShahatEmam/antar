package com.anter.anter.jpaRepo;

import com.anter.anter.model.licences.BusinessLicence;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BusinessLicenceRepo extends JpaRepository<BusinessLicence,Long> {
}
