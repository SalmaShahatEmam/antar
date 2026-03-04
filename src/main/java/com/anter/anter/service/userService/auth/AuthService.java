package com.anter.anter.service.userService.auth;

import com.anter.anter.dto.user.auth.LoginRequest;
import com.anter.anter.dto.user.auth.SignUpRequest;
import com.anter.anter.dto.user.messageModel.MessageModel;
import com.anter.anter.dto.user.messageModel.MessageModelLogin;
import com.anter.anter.model.users.Account;
import com.anter.anter.model.licences.BusinessLicence;
import com.anter.anter.model.licences.DeaCertificate;
import com.anter.anter.model.licences.ResaleCertificate;
import com.anter.anter.model.licences.StatePharmacyLicence;
import com.anter.anter.model.users.User;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

public interface AuthService {
    MessageModel signupService(SignUpRequest signUpRequest)throws Exception;
    MessageModelLogin loginService(LoginRequest loginRequest)throws Exception;
    User checkEmailByToken(String token);
    BusinessLicence convertMultiPartFileToBusinessFile(MultipartFile multipartFile, Account account) throws IOException;
    DeaCertificate convertMultiPartFileToDea(MultipartFile multipartFile, Account account) throws IOException;
    StatePharmacyLicence convertMultiPartFileToStatePharmacy(MultipartFile multipartFile, Account account) throws IOException;
    ResaleCertificate convertMultiPartFileToResale(MultipartFile multipartFile, Account account) throws IOException;
}
