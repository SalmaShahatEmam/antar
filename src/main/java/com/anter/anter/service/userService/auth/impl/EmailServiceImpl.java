package com.anter.anter.service.userService.auth.impl;

import com.anter.anter.service.userService.auth.EmailService;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

@Service
public class EmailServiceImpl implements EmailService {

    private final JavaMailSender javaMailSender;

    @Autowired
    public EmailServiceImpl(JavaMailSender javaMailSender) {
        this.javaMailSender = javaMailSender;
    }

    @Override
    public void resetPasswordWithEmail(String toEmail, String token) throws MessagingException {
        try {
            String subject = "Reset Your Password";

            String body = "Copy the OTP to reset your password:" + token;
            MimeMessage mimeMessage = javaMailSender.createMimeMessage();
            MimeMessageHelper mimeMessageHelper = new MimeMessageHelper(mimeMessage);
            mimeMessageHelper.setSubject(subject);
            mimeMessageHelper.setText(body);
            mimeMessageHelper.setTo(toEmail);
            mimeMessageHelper.setFrom("shehabemamsaeedsaid@gmail.com");
            javaMailSender.send(mimeMessage);
        } catch (MessagingException e) {
            throw new MessagingException(e.toString());
        }
    }
}
