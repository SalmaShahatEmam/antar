package com.anter.anter.controller.AdminController;

import com.anter.anter.dto.admin.*;
import com.anter.anter.dto.response.AllUserResponse;
import com.anter.anter.dto.response.CustomPageResponse;
import com.anter.anter.dto.user.messageModel.MessageModel;
import com.anter.anter.dto.user.messageModel.MessageToAll;
import com.anter.anter.service.adminUser.usersToAdmin.UsersToAdminService;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/admin")
public class UaserToAdminController {

    @Autowired
    private UsersToAdminService users;

    @GetMapping("/all_users")
    public ResponseEntity<CustomPageResponse<AllUsersDto>> getAllUsers(@RequestParam(defaultValue = "0") int pageNumber, @RequestParam(defaultValue = "2") int pageSize) {
        return ResponseEntity.ok(users.getAllUsers(pageNumber,pageSize));
    }


    @DeleteMapping("/delete_user_by_id/{id}")
    public ResponseEntity<MessageToAll> deleteUser(@PathVariable Long id) {
        return ResponseEntity.ok(users.deletUser(id));
    }
    @PatchMapping("activation_user/{id}")
    public ResponseEntity<MessageToAll> disactiveUser(@PathVariable Long id,@RequestParam("activate") boolean isActive){
        return ResponseEntity.ok(users.disactiveUser(id,isActive));
    }
    //pending
    @PutMapping("update_term/{id}")
    public ResponseEntity<MessageToAll> updateTerm(@PathVariable Long id,@RequestBody TermsDto termsDto){
        return ResponseEntity.ok(users.updateTermUser(id,termsDto));
    }
    @PatchMapping("/update_user_term_&&_tier")
     public ResponseEntity<MessageToAll> updateUser( @ModelAttribute UpdateUserDto allUsers){
        return  ResponseEntity.ok(users.updateUser(allUsers));
    }
    @PostMapping("/create_tier")
    public ResponseEntity<MessageToAll> createTier(@Validated @RequestBody TierDto tierDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(users.createTier(tierDto));
    }
    @GetMapping("/get_tiers")
    public ResponseEntity<Map<String, List<TierDto>>> getTiers(){
        return ResponseEntity.ok(Map.of("All tiers",users.getTiers()));
    }

    @PutMapping("/update_tier")
    public ResponseEntity<MessageToAll> updateTier(@RequestBody TierDto tierDto){
        return ResponseEntity.status(HttpStatus.OK).body(users.updateTier(tierDto));
    }
    @GetMapping("/get_tier_by_id/{id}")
    public ResponseEntity<TierDto> getTierById(@PathVariable Long id){
        return ResponseEntity.ok(users.getTierById(id));
    }
    @DeleteMapping("/delete_tier/{id}")
    public ResponseEntity<MessageToAll> deleteById(@PathVariable Long id){
        return  ResponseEntity.ok(users.deleteTierById(id));
    }
}
