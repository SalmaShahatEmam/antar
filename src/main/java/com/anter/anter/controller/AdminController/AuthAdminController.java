package com.anter.anter.controller.AdminController;

import com.anter.anter.dto.user.auth.LoginRequest;
import com.anter.anter.dto.user.messageModel.MessageModel;
import com.anter.anter.dto.user.messageModel.MessageModelLogin;
import com.anter.anter.service.adminUser.auth.AuthAdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth_admin")
public class AuthAdminController {
    @Autowired
   private AuthAdminService authAdminService;
    @PostMapping("/login")
    public ResponseEntity<MessageModelLogin> loginAdmin(@RequestBody LoginRequest loginRequest) throws Exception {
        MessageModelLogin messageModel =     authAdminService.loginAdmin(loginRequest);
    return  ResponseEntity.ok(messageModel);
    }

}
