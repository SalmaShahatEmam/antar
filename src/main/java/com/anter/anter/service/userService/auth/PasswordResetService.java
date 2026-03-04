package com.anter.anter.service.userService.auth;

import com.anter.anter.dto.user.messageModel.MessageModel;
import jakarta.mail.MessagingException;

public interface PasswordResetService {
    public MessageModel insertTokenAndSendEmail(String email) throws MessagingException;
    public MessageModel updatePasswordByTokenAndNewPass(String token,String pass);
}
