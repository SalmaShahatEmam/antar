package com.anter.anter.jpaRepo;

import com.anter.anter.model.licences.ResaleCertificate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ResaleCertificateRepo extends JpaRepository<ResaleCertificate,Long> {
}
