package com.anter.anter.controller.offerController;

import com.anter.anter.dto.products.OffersDto;
import com.anter.anter.dto.products.OffersDtoGetit;
import com.anter.anter.dto.user.messageModel.MessageToAll;
import com.anter.anter.model.products.offer.StaticOffers;
import com.anter.anter.service.offerService.OfferService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;
@RestController
@RequestMapping("/offer")
public class OfferController {
    @Autowired
    private OfferService offerService;
    @PostMapping("/add")
    public ResponseEntity<MessageToAll> addOffer(@RequestBody OffersDto offersDto){
     return  ResponseEntity.ok(offerService.addOfferS(offersDto));
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<MessageToAll> deleteOffer(@PathVariable Long id){
        return ResponseEntity.ok(offerService.deleteOffer(id));
    }
    @PatchMapping("/update/{productId}")
    public ResponseEntity<MessageToAll> updateOffer(@PathVariable Long productId,@ModelAttribute StaticOffers numberOfStatic){
        return ResponseEntity.ok(offerService.updateOffer(productId,numberOfStatic));
    }
    @GetMapping("/get-all")
    public ResponseEntity<List<OffersDtoGetit>> getAll(){
        return ResponseEntity.ok(offerService.getAll());
    }
    @GetMapping("/get/{id}")
    public ResponseEntity<OffersDtoGetit> getById(@PathVariable Long id){
        return ResponseEntity.ok(offerService.getByid(id));
    }
}
