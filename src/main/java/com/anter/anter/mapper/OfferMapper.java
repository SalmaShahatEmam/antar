package com.anter.anter.mapper;

import com.anter.anter.dto.products.OffersDto;
import com.anter.anter.dto.products.OffersDtoGetit;
import com.anter.anter.model.products.offer.Offers;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import java.util.*;
@Mapper(componentModel = "spring")
public interface OfferMapper {
    @Mapping(target ="product.id" ,ignore = true)
    @Mapping(target = "staticOffers", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "updatedBy", ignore = true)
    Offers toCore(OffersDto offersDto);

    OffersDtoGetit toDto(Offers offers);

    List<OffersDtoGetit> toListDto(List<Offers> offersList);
}
