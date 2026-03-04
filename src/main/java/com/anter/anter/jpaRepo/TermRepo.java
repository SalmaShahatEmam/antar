package com.anter.anter.jpaRepo;

import com.anter.anter.model.users.Terms;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TermRepo extends JpaRepository<Terms,Long> {
}
