package com.anter.anter.jpaRepo;

import com.anter.anter.model.users.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@EnableJpaRepositories
public interface AccountRepo extends JpaRepository<Account, Long> {
    @Query("SELECT a FROM Account a JOIN FETCH a.user u LEFT JOIN FETCH a.tier t LEFT JOIN FETCH a.wallet w LEFT JOIN FETCH a.terms tr WHERE u.email = :email")
    Optional<Account> findByUserEmailWithDetails(@Param("email") String email);
    @Query("SELECT a FROM Account a LEFT JOIN FETCH a.terms t WHERE a.accountId = :accountId")
    Optional<Account> findByIdWithTerms(@Param("accountId") Long accountId);

    @Query("SELECT a FROM Account a LEFT JOIN FETCH a.wallet w WHERE a.accountId = :accountId")
    Optional<Account> findByIdWithWallet(@Param("accountId") Long accountId);
}
