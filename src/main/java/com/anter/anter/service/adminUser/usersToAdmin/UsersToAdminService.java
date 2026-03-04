package com.anter.anter.service.adminUser.usersToAdmin;

import com.anter.anter.dto.admin.AllUsersDto;
import com.anter.anter.dto.admin.TierDto;
import com.anter.anter.dto.admin.UpdateUserDto;
import com.anter.anter.dto.response.AllUserResponse;
import com.anter.anter.dto.admin.TermsDto;
import com.anter.anter.dto.response.CustomPageResponse;
import com.anter.anter.dto.user.messageModel.MessageToAll;

import java.util.List;

public interface UsersToAdminService {
    public CustomPageResponse<AllUsersDto> getAllUsers(int pageNumber, int pageSize);

    MessageToAll deletUser(Long id);

    MessageToAll disactiveUser(Long id,boolean isActive);

    MessageToAll updateTermUser(Long id,TermsDto termsDto);



    MessageToAll updateUser(UpdateUserDto allUsersDto);

    MessageToAll createTier(TierDto tierDto);

    List<TierDto> getTiers();

    MessageToAll updateTier(TierDto tierDto);

    TierDto getTierById(Long id);

    MessageToAll deleteTierById(Long id);
}
