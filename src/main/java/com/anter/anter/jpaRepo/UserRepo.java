package com.anter.anter.jpaRepo;

import com.anter.anter.model.users.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.Optional;

@Repository
@EnableJpaRepositories
public interface UserRepo extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
    // use jpql the better native sql to must use count query and native query
    @Query(value = "SELECT DISTINCT u FROM User u  join u.roles r where r.role <> 'ROLE_ADMIN'")
    Page<User> findAllWithoutAdmin(Pageable pageable);
    @Transactional
    //modifing to donot hibernate see it ->select
    @Modifying
    @Query(value = "UPDATE Account a set a.businessLicenceExpirationDate= :localDate ,a.isAccountStatus=false  WHERE a.accountId = :id")
    int updateExpDateById(@Param("id") Long id,@Param("localDate") LocalDate localDate);

}
