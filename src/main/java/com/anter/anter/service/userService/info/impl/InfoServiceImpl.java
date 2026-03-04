package com.anter.anter.service.userService.info.impl;

import com.anter.anter.dto.admin.AllUsersDto;
import com.anter.anter.dto.notification.NotificationDto;
import com.anter.anter.dto.user.address.AddressDetailsDto;
import com.anter.anter.dto.user.messageModel.MessageToAll;
import com.anter.anter.mapper.UserMapper;
import com.anter.anter.model.addresses.AddressDetails;
import com.anter.anter.model.users.Account;
import com.anter.anter.model.users.User;
import com.anter.anter.jpaRepo.AccountRepo;
import com.anter.anter.jpaRepo.AdditionalAddressesRepo;
import com.anter.anter.jpaRepo.UserRepo;
import com.anter.anter.service.notificationService.NotificationService;
import com.anter.anter.service.userService.info.InfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.Objects;

@Service
public class InfoServiceImpl implements InfoService {
@Autowired
    private UserRepo userRepo;
@Autowired
private AdditionalAddressesRepo additionalAddressesRepo;
@Autowired
private AccountRepo accountRepo;
@Autowired
private NotificationService notificationService;


    @Override
    public AllUsersDto getUserById(Long id) {
        User user =userRepo.findById(id).orElseThrow(() -> new RuntimeException("Don\'t find user"));
       return UserMapper.userMapper.userToAllUsersDto(user);
    }
@Transactional
    @Override
    public MessageToAll updateStatusByIdService(Long id, LocalDate expDate) {
      if(expDate.isBefore(LocalDate.now())){
          throw new RuntimeException("Expiration Date");
      }
      userRepo.updateExpDateById(id,expDate);
      return new  MessageToAll("Success Updated expiration date",expDate);
    }

    @Override
     public MessageToAll addAdditionalAddresses(AddressDetailsDto addressDetails, Long id) {
        AddressDetails addressDetails1 =     UserMapper.userMapper.dtotocore(addressDetails);
       User user = userRepo.findById(id).orElseThrow(() ->  new RuntimeException("User not found"));

        addressDetails1.setAccount(user.getAccount());

   AddressDetails saved =  additionalAddressesRepo.save(addressDetails1);
            AddressDetailsDto addressDetailsD =     UserMapper.userMapper.coreToDto(saved);

            return new MessageToAll("Success added additional address",addressDetailsD);

    }

    @Override
    public MessageToAll deleteAddtionalAddress(Long id) {
        additionalAddressesRepo.findById(id).orElseThrow(() ->  new RuntimeException("address not found"));
       additionalAddressesRepo.deleteById(id);
       return new MessageToAll("success deleted address");
    }

    @Override
    public MessageToAll deleteUser(Long id) {
        userRepo.findById(id).orElseThrow(() ->  new RuntimeException("address not found"));
        userRepo.deleteById(id);
        return new MessageToAll("success deleted user");
    }

    @Override
    public User getUser(String userEmail) {
        return userRepo.findByEmail(userEmail)
                .orElseThrow(() -> new RuntimeException("User not found with email: " + userEmail));
    }

    @Override
    public Account getAccount(String userEmail) {
        return accountRepo.findByUserEmailWithDetails(userEmail)
                .orElseThrow(() -> new RuntimeException("Account not found for user: " + userEmail));
    }

    @Override
    @Transactional
    public MessageToAll checkAndDeactivateExpiredLicense(Long userId) {
        User user = userRepo.findById(userId)
                .orElseThrow(() -> new UsernameNotFoundException("User with ID " + userId + " not found."));

        LocalDate expiryDate = user.getAccount().getBusinessLicenceExpirationDate();

        if (expiryDate.isBefore(LocalDate.now())) {

          user.setCurrentToken(null);
            user.getAccount().setIsAccountStatus(false);
            userRepo.save(user);

            NotificationDto notificationDto = new NotificationDto();
            notificationDto.setUserId(user.getId());
            notificationDto.setTitle("Action Required: License Expired!");
            notificationDto.setMessage("Your business license has expired. Your account has been temporarily deactivated. Please renew it immediately.");

            notificationService.saveNotification(notificationDto, user.getEmail());

            return new MessageToAll<>("Account deactivated due to expired business license.");

        } else {
            return new MessageToAll<>("The business license is valid. Expiry Date: " + expiryDate.toString());
        }
    }


}
