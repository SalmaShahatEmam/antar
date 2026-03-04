package com.anter.anter.jpaRepo;

import com.anter.anter.model.licences.DeaCertificate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DeaCertificateRepo extends JpaRepository<DeaCertificate,Long> {
}
