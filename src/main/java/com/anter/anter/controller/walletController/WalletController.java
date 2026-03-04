package com.anter.anter.controller.walletController;

import com.anter.anter.dto.user.messageModel.MessageModel;
import com.anter.anter.dto.user.messageModel.MessageToAll;
import com.anter.anter.dto.user.wallet.WalletDto;
import com.anter.anter.service.walletService.WalletService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/wallet")
public class WalletController {
    private WalletService walletService;
    @Autowired
    public WalletController(WalletService walletService){
        this.walletService=walletService;
    }
    @PostMapping("/add_wallet")
    public ResponseEntity<MessageToAll> addWallet(@Validated @RequestBody WalletDto walletDto)throws Exception{
        return ResponseEntity.created(URI.create("/wallet/add_wallet")).body(walletService.addWallet(walletDto));
    }
    @PutMapping("/increase_amount")
    public ResponseEntity<MessageToAll> increaseAmount(@Validated @RequestBody WalletDto walletDto)throws Exception{
        return ResponseEntity.created(URI.create("/wallet/add_wallet")).body(walletService.increaseAmount(walletDto));
    }
}
