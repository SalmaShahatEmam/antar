package com.anter.anter.jpaRepo;

import com.anter.anter.model.products.offer.Offers;
import com.anter.anter.model.products.offer.StaticOffers;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OfferRepo extends JpaRepository<Offers,Long> {
    Offers findByStaticOffers(StaticOffers staticOffers);
}
