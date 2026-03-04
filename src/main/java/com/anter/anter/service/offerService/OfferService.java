package com.anter.anter.service.offerService;

import com.anter.anter.dto.products.OffersDto;
import com.anter.anter.dto.products.OffersDtoGetit;
import com.anter.anter.dto.user.messageModel.MessageToAll;
import com.anter.anter.model.products.offer.StaticOffers;

import java.util.*;
public interface OfferService {
    MessageToAll addOfferS(OffersDto offersDto);

    MessageToAll deleteOffer(Long id);

    MessageToAll updateOffer(Long id, StaticOffers numberOfStatic);

   List<OffersDtoGetit> getAll();

    OffersDtoGetit getByid(Long id);
}
