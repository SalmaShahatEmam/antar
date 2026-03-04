package com.anter.anter.jpaRepo;

import com.anter.anter.model.order.Cart;
import com.anter.anter.model.users.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface CartRepo extends JpaRepository<Cart, Long> {
    @Query("SELECT c FROM Cart c WHERE c.user = :user")
    Optional<Cart> findByUser(@Param("user") User user);
    Optional<Cart> findByUser_Id(Long userId); // لتسهيل البحث بالـ ID
}
