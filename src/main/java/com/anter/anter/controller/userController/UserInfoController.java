package com.anter.anter.controller.userController;

import com.anter.anter.config.jwt.TokenHandler;
import com.anter.anter.dto.admin.AllUsersDto;
import com.anter.anter.dto.user.address.AddressDetailsDto;
import com.anter.anter.dto.user.messageModel.MessageToAll;
import com.anter.anter.mapper.UserMapper;
import com.anter.anter.model.users.User;
import com.anter.anter.service.userService.info.InfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.Map;

@RestController
@RequestMapping("/info")
public class UserInfoController {
    @Autowired
    private InfoService infoService;
    @Autowired
    private TokenHandler tokenHandler;
    @GetMapping("/get_user/{id}")
    public ResponseEntity<Map<String,AllUsersDto>> getUserById(@PathVariable Long id){
        return ResponseEntity.ok(Map.of("UserInfo",infoService.getUserById(id)));
    }
    @GetMapping("/get_user")
    public ResponseEntity<Map<String,AllUsersDto>> getUserById( @RequestHeader("Authorization") String tokenHeader){
        String tokenParse = tokenHeader.substring(7);
        String role = tokenHandler.getAccountType(tokenParse);
        String email = tokenHandler.getEmail(tokenParse);
       User user =  infoService.getUser(email);
       AllUsersDto allUsersDto = UserMapper.userMapper.userToAllUsersDto(user);
        return ResponseEntity.ok(Map.of("UserInfo",allUsersDto));
    }
   @PatchMapping("/status_user/{id}")
    public ResponseEntity<MessageToAll> updateExpLicDateById(@PathVariable Long id,
                                                             @RequestParam("date")@DateTimeFormat(iso = DateTimeFormat.ISO.DATE)LocalDate expDate){
        return  ResponseEntity.ok(infoService.updateStatusByIdService(id,expDate));
   }
   @PostMapping("/add_additional_addresses/{id}")
    public ResponseEntity<MessageToAll> addAdditionalAddresses(@RequestBody AddressDetailsDto addressDetails,
                                                               @PathVariable("id") Long id){
       return ResponseEntity.ok(infoService.addAdditionalAddresses(addressDetails,id));
   }
   @DeleteMapping("/delete_additional_address/{id}")
    public ResponseEntity<MessageToAll> deleteAdditionalAddress(@PathVariable Long id){
        return ResponseEntity.ok(infoService.deleteAddtionalAddress(id));
   }
   @DeleteMapping("/delete_user/{id}")
    public  ResponseEntity<MessageToAll> deleteUser(@PathVariable Long id){
        return ResponseEntity.ok(infoService.deleteUser(id));
   }
    @PatchMapping("/check-date/userId={id}")
    public ResponseEntity<MessageToAll> checkDate(@PathVariable Long id){
        return ResponseEntity.ok(infoService.checkAndDeactivateExpiredLicense(id));
    }
}
