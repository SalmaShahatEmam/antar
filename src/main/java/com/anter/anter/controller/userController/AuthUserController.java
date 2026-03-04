package com.anter.anter.controller.userController;

import com.anter.anter.dto.user.auth.LoginRequest;
import com.anter.anter.dto.user.auth.SignUpRequest;
import com.anter.anter.dto.user.messageModel.MessageModel;
import com.anter.anter.dto.user.messageModel.MessageModelLogin;
import com.anter.anter.dto.user.messageModel.MessageToAll;
import com.anter.anter.service.userService.auth.AuthService;
import com.anter.anter.service.userService.auth.PasswordResetService;
import jakarta.mail.MessagingException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/auth")
public class AuthUserController {
@Autowired
private AuthService authService;
@Autowired
private PasswordResetService passwordResetService;
    @PostMapping("/sign_up")
    public ResponseEntity<MessageModel> authUser(@Validated @ModelAttribute SignUpRequest signUpRequest) throws Exception {
        MessageModel response = authService.signupService(signUpRequest);
     return ResponseEntity.created(URI.create("/auth/sign_up")).body(response);
    }
    @PostMapping("/login")
    public  ResponseEntity<MessageModelLogin> loginUser (@Validated @RequestBody LoginRequest loginRequest)throws Exception{
        MessageModelLogin messageModel = authService.loginService(loginRequest);
        return  ResponseEntity.ok(messageModel);
    }
    @PostMapping("/send_otp")
    public ResponseEntity<MessageModel> sendOtp(@RequestParam String email) throws MessagingException {
        MessageModel messageModel = passwordResetService.insertTokenAndSendEmail(email);
        return ResponseEntity.ok(messageModel);
    }

    @PostMapping("/reset_password")
    public ResponseEntity<MessageModel> resetPassword(@RequestParam("otp") String token,@RequestParam("password") String newPass)  {
        MessageModel messageModel = passwordResetService.updatePasswordByTokenAndNewPass(token,newPass);
        return ResponseEntity.ok(messageModel);
    }


}
