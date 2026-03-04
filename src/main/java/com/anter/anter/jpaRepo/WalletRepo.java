package com.anter.anter.jpaRepo;

import com.anter.anter.model.users.Wallet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface WalletRepo extends JpaRepository<Wallet,Long> {
    Wallet findByAccount_AccountId(Long id);
}
