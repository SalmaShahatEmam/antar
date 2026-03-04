package com.anter.anter.controller.cartController;

import com.anter.anter.config.jwt.TokenHandler;
import com.anter.anter.dto.order.AddItemToCartRequestDto;
import com.anter.anter.dto.order.CartDto;
import com.anter.anter.dto.user.messageModel.MessageToAll;
import com.anter.anter.service.cartService.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
@ConditionalOnProperty(
        value = "spring.kafka.enabled",
        havingValue = "false",
        matchIfMissing = false
)
@RestController
@RequestMapping("/cart")
public class CartController {
    @Autowired
    private CartService cartService;
    @Autowired
    private TokenHandler tokenHandler;
@PostMapping("/add")
    public ResponseEntity<MessageToAll> addCart(@RequestHeader("Authorization") String key,
                                                @RequestBody AddItemToCartRequestDto addItem){
    String tokenParse = key.substring(7);
   String email=  tokenHandler.getEmail(tokenParse);
    return ResponseEntity.created(URI.create("/cart/add")).body(cartService.addCart(email,addItem));
}
@PatchMapping("/edit")
    public ResponseEntity<MessageToAll> editCart(@RequestHeader("Authorization") String key,@RequestBody AddItemToCartRequestDto addItem){
    String tokenParse = key.substring(7);
    String email=  tokenHandler.getEmail(tokenParse);
    return ResponseEntity.created(URI.create("/cart/add")).body(cartService.addCart(email,addItem));
}
@PatchMapping("/delete/cartItemId={id}")
    public ResponseEntity<MessageToAll> deleteCart(@RequestHeader("Authorization") String key,
                                                   @PathVariable Long id,@RequestParam int quantity){
    String tokenParse = key.substring(7);
    String email=  tokenHandler.getEmail(tokenParse);
    return ResponseEntity.ok(cartService.removeItemFromCart(email,id,quantity));
}
@GetMapping("/get-all")
    public ResponseEntity<CartDto> getCart(@RequestHeader("Authorization") String key){
    String tokenParse = key.substring(7);
    String email=  tokenHandler.getEmail(tokenParse);
    return ResponseEntity.ok(cartService.getUserCart(email));
}

}
