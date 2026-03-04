package com.anter.anter.jpaRepo;

import com.anter.anter.model.users.ContactUs;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ContactUsRepo extends JpaRepository <ContactUs,Long>{
}
