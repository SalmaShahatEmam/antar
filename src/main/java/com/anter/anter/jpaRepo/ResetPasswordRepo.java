package com.anter.anter.jpaRepo;

import com.anter.anter.model.users.ResetPasswordModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ResetPasswordRepo extends JpaRepository<ResetPasswordModel,Long> {
    ResetPasswordModel findByTokenRandom(String token);
}
