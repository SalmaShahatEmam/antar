package com.anter.anter.service.adminUser.auth;

import com.anter.anter.dto.user.auth.LoginRequest;
import com.anter.anter.dto.user.messageModel.MessageModel;
import com.anter.anter.dto.user.messageModel.MessageModelLogin;

public interface AuthAdminService {
    public MessageModelLogin loginAdmin(LoginRequest loginRequest)throws Exception;
}
