package com.anter.anter.service.userService.auth.impl;

import com.anter.anter.dto.user.messageModel.MessageModel;
import com.anter.anter.model.users.ResetPasswordModel;
import com.anter.anter.model.users.User;
import com.anter.anter.jpaRepo.ResetPasswordRepo;
import com.anter.anter.jpaRepo.UserRepo;
import com.anter.anter.service.userService.auth.EmailService;
import com.anter.anter.service.userService.auth.PasswordResetService;
import com.anter.anter.setting.exception.EmailNotFoundException;
import com.anter.anter.util.ConstantString;
import com.anter.anter.util.OTPUtil;
import jakarta.mail.MessagingException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.Optional;

@Service
public class PasswordResetServiceImpl implements PasswordResetService {

    @Autowired
    private UserRepo userRepo;
    @Autowired
    private ResetPasswordRepo resetPasswordRepo;

    @Autowired
    private EmailService emailService;
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public MessageModel insertTokenAndSendEmail(String email) throws MessagingException {
        Optional<User> user = userRepo.findByEmail(email);
        if(user.isEmpty())throw new EmailNotFoundException("Don\'t found your email");
        ResetPasswordModel resetPasswordModel = new ResetPasswordModel();
        String token = OTPUtil.generateOTP();
        resetPasswordModel.setUser(user.get());
        resetPasswordModel.setTokenRandom(token);
        resetPasswordModel.setLocalDateTime(LocalDateTime.now().plusMinutes(10));
        resetPasswordRepo.save(resetPasswordModel);

        emailService.resetPasswordWithEmail(email, token);
        return new MessageModel(ConstantString.sentEmail);
    }

    @Override
    public MessageModel updatePasswordByTokenAndNewPass(String token, String pass) {
        ResetPasswordModel resetPasswordModel = resetPasswordRepo.findByTokenRandom(token);
        if (Objects.isNull(resetPasswordModel) || resetPasswordModel.getLocalDateTime().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("Invalid or expired token");
        }
        User user = resetPasswordModel.getUser();
        user.setPassword(passwordEncoder.encode(pass));
        userRepo.save(user);
        resetPasswordRepo.delete(resetPasswordModel);
        return new MessageModel("Password reset successfully");
    }


}
