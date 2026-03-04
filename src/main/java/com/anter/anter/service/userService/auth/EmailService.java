package com.anter.anter.service.userService.auth;

import jakarta.mail.MessagingException;

public interface EmailService {
    public void resetPasswordWithEmail(String toEmail,String token) throws MessagingException;
}
