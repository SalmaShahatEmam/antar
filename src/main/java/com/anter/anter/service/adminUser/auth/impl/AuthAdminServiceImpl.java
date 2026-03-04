package com.anter.anter.service.adminUser.auth.impl;

import com.anter.anter.config.jwt.TokenHandler;
import com.anter.anter.dto.user.auth.LoginRequest;
import com.anter.anter.dto.user.messageModel.MessageModelLogin;
import com.anter.anter.model.users.User;
import com.anter.anter.jpaRepo.UserRepo;
import com.anter.anter.service.adminUser.auth.AuthAdminService;
import com.anter.anter.setting.exception.EmailNotFoundException;
import com.anter.anter.setting.exception.WrongPasswordException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Objects;
import java.util.Optional;

@Service
public class AuthAdminServiceImpl implements AuthAdminService {
    @Autowired
    private UserRepo userRepo;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private TokenHandler tokenHandler;

    @Override
    @Transactional
    public MessageModelLogin loginAdmin(LoginRequest loginRequest) throws Exception {
        Optional<User> user = userRepo.findByEmail(loginRequest.getEmail());
        if (user.get().getRoles().stream().anyMatch(role -> !Objects.equals(role.getRole(), "ROLE_ADMIN"))) {
            throw new Exception("Don\'t have access to admin");
        }
        if(user.isEmpty())throw new EmailNotFoundException("Don\'t found your email");

        boolean isPass = passwordEncoder.matches(loginRequest.getPass(), user.get().getPassword());
        if (isPass) {
            String token =    tokenHandler.createKey(user.get());
            user.get().setCurrentToken(token);
            userRepo.save(user.get());
            return new MessageModelLogin(token,"Successful Login",user.get().getAccount().getPrimaryContactName());
        } else if(!isPass){
            throw new WrongPasswordException("The password used incorrect,Please try again");
        }else{
            throw new RuntimeException("Error 404");
        }

    }
}
