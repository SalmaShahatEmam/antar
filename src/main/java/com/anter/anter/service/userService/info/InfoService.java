package com.anter.anter.service.userService.info;

import com.anter.anter.dto.admin.AllUsersDto;
import com.anter.anter.dto.user.address.AddressDetailsDto;
import com.anter.anter.dto.user.messageModel.MessageToAll;
import com.anter.anter.model.users.Account;
import com.anter.anter.model.users.User;

import java.time.LocalDate;

public interface InfoService {

    AllUsersDto getUserById(Long id);

    MessageToAll updateStatusByIdService(Long id, LocalDate expDate);

    MessageToAll addAdditionalAddresses(AddressDetailsDto addressDetails, Long id);

    MessageToAll deleteAddtionalAddress(Long id);

    MessageToAll deleteUser(Long id);
    User getUser(String userEmail);
    Account getAccount(String userEmail);

    MessageToAll checkAndDeactivateExpiredLicense(Long id);
}
