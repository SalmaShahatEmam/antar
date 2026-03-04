package com.anter.anter.jpaRepo;

import com.anter.anter.model.order.Cart;
import com.anter.anter.model.order.CartItem;
import com.anter.anter.model.products.ProductBatch;
import com.anter.anter.model.products.Products;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface CartItemRepo extends JpaRepository<CartItem, Long> {
    Optional<CartItem> findByCartAndProductBatch(Cart cart, ProductBatch productBatch);
    Optional<CartItem> findByCartAndProductAndProductBatchIsNull(Cart cart,Products products);
    List<CartItem> findAllByCart(Cart cart);

    @Query("SELECT  ci FROM CartItem ci " +
            "LEFT JOIN FETCH ci.productBatch pb " +
            "LEFT JOIN FETCH pb.product p " +
            "LEFT JOIN FETCH p.manufacturers m " +
            "LEFT JOIN FETCH p.productPhoto.photoFile pf " +
            "WHERE ci.cart = :cart AND ci.id IS NOT NULL")
    List<CartItem> findByCartWithProductAndBatchAndManufacturers(@Param("cart") Cart cart);
    void deleteAllByCart_Id(Long id);
}
