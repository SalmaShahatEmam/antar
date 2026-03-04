package com.anter.anter.service.offerService.impl;

import com.anter.anter.dto.products.OffersDto;
import com.anter.anter.dto.products.OffersDtoGetit;
import com.anter.anter.dto.user.messageModel.MessageToAll;
import com.anter.anter.mapper.OfferMapper;
import com.anter.anter.model.products.Products;
import com.anter.anter.model.products.offer.Offers;
import com.anter.anter.model.products.offer.StaticOffers;
import com.anter.anter.jpaRepo.OfferRepo;
import com.anter.anter.jpaRepo.ProductsRepo;
import com.anter.anter.service.offerService.OfferService;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@Slf4j
public class OfferServiceImpl implements OfferService {
    @Autowired
    private OfferRepo offerRepo;
    @Autowired
    private OfferMapper offerMapper;
    @Autowired
    private ProductsRepo productsRepo;

    @Override
    @Transactional
    public MessageToAll addOfferS(OffersDto offersDto) {
        Products products = productsRepo.findById(offersDto.getProductId()).orElseThrow(() -> new RuntimeException("Don't found product"));
        Offers offers = offerMapper.toCore(offersDto);
        offers.setProduct(products);
        offers.setStaticOffers(StaticOffers.NO_STATIC);
        offerRepo.save(offers);
        return new MessageToAll<>("Created offer");
    }

    @Override
    @Transactional
    public MessageToAll deleteOffer(Long id) {
        offerRepo.deleteById(id);
        return new MessageToAll<>("Success delete offer");
    }

    @Override
    @Transactional
    public MessageToAll updateOffer(Long productId, StaticOffers numberOfStatic) {
        try {
            try {
                log.warn("hi bb");
                Products products = productsRepo.findById(productId).orElseThrow(() -> new RuntimeException("Don't found product"));
                Offers offers = offerRepo.findByStaticOffers(numberOfStatic);
                offerRepo.deleteById(offers.getId());
                offers.setStaticOffers(numberOfStatic);
                offers.setProduct(products);
                offerRepo.save(offers);
                return new MessageToAll<>("Success change offer");
            } catch (IllegalArgumentException e) {
                throw new IllegalArgumentException(e);
            }
            } catch (Exception e) {
            throw new RuntimeException("Error" + e);
        }

    }

    @Override
    public List<OffersDtoGetit> getAll() {
       List<Offers> offers = offerRepo.findAll();
       return offerMapper.toListDto(offers);


    }

    @Override
    public OffersDtoGetit getByid(Long id) {
        Offers offers = offerRepo.findById(id).orElseThrow(() -> new RuntimeException("No offers"));
       return offerMapper.toDto(offers);
    }


}
