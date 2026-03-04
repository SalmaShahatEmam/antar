package com.anter.anter.service.adminUser.usersToAdmin.impl;

import com.anter.anter.dto.admin.*;
import com.anter.anter.dto.response.AllUserResponse;
import com.anter.anter.dto.response.CustomPageResponse;
import com.anter.anter.dto.user.messageModel.MessageToAll;
import com.anter.anter.mapper.UserMapper;
import com.anter.anter.model.users.Account;
import com.anter.anter.model.users.Terms;
import com.anter.anter.model.users.Tier;
import com.anter.anter.model.users.User;
import com.anter.anter.jpaRepo.TermRepo;
import com.anter.anter.jpaRepo.TierRepo;
import com.anter.anter.jpaRepo.UserRepo;
import com.anter.anter.service.adminUser.usersToAdmin.UsersToAdminService;
import com.anter.anter.service.userService.auth.AuthService;
import com.anter.anter.util.ConstantString;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

@Service
public class UsersToAdminServiceImpl implements UsersToAdminService {
    @Autowired
    private UserRepo userRepo;
    @Autowired
    private TermRepo termRepo;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private AuthService authService;
    @Autowired
    private TierRepo tierRepo;

    @Override
    public CustomPageResponse<AllUsersDto> getAllUsers(int pageNumber, int pageSize) {
        Sort sort = Sort.by(Sort.Direction.ASC, "email");
        Pageable pageable = PageRequest.of(pageNumber, pageSize, sort);
        Page<User> userPage = userRepo.findAllWithoutAdmin(pageable);
        Page<AllUsersDto> allUsersDtos = userPage.map(UserMapper.userMapper::userToAllUsersDto);
        return new CustomPageResponse<>(allUsersDtos);
    }

    @Override
    public MessageToAll deletUser(Long id) {
        userRepo.deleteById(id);
        return new MessageToAll("Success deleted", null);
    }

    @Override
    public MessageToAll disactiveUser(Long id, boolean isActive) {
        User user1 = userRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with email: " + id));

        boolean isNewActive;
        if (isActive) {
            isNewActive = true;
            user1.getAccount().setIsAccountStatus(isNewActive);
            userRepo.save(user1);
            return new MessageToAll("Success Active account");
        } else {
            isNewActive = false;
            user1.getAccount().setIsAccountStatus(isNewActive);
          userRepo.save(user1);
            return new MessageToAll("Success dis active account");
        }


    }

    @Override
    public MessageToAll updateTermUser(Long id, TermsDto termsDto) {

        Optional<Terms> termsUser = termRepo.findById(id);
        if (termsUser == null) throw new RuntimeException("Occurring error");
        Terms terms = UserMapper.userMapper.termsDtoToTerms(termsDto);
        terms.setAccount(termsUser.get().getAccount());
        Terms terms1 = termRepo.save(terms);
        return new MessageToAll("Success updated terms");
    }

    @Transactional
    @Override
    public MessageToAll updateUser(UpdateUserDto allUsersDto) {
        try {
            User user = userRepo.findById(allUsersDto.getId()).orElseThrow(() -> new RuntimeException(ConstantString.emailUpdate));

            Account account = user.getAccount();
            Terms terms = account.getTerms();
            terms.setCach(allUsersDto.getIsCach());
            terms.setTerm30(allUsersDto.getIsTerm30());
            terms.setTerm60(allUsersDto.getIsTerm60());
            terms.setAccount(account);
           if(allUsersDto.getTierId()!=null){
            Tier tier = new Tier();
            tier.setTierId(allUsersDto.getTierId());
            account.setTier(tier);
           }
           account.setTerms(terms);
            user.setAccount(account);
            User saved = userRepo.save(user);

            return new MessageToAll("Success updated term & tier");
        } catch (Exception e) {
            throw new RuntimeException(e.toString());
        }

    }

    @Override
    public MessageToAll createTier(TierDto tierDto) {
        Tier tier = UserMapper.userMapper.tierDtoToTier(tierDto);
     Tier tier1=   tierRepo.save(tier);
        return new MessageToAll("Success created tier",tier1);
    }

    @Override
    public List<TierDto> getTiers() {
        List<Tier> tiers = tierRepo.findAll();
        return UserMapper.userMapper.listCoreToListTierDto(tiers);
    }

    @Override
    public MessageToAll updateTier(TierDto tierDto) {
      Tier tier =   tierRepo.findById(tierDto.getTierId()).orElseThrow(() -> new RuntimeException("Tier not found"));
      Tier saved=  tierRepo.save(tier);
        return new MessageToAll("Success updated tier",saved);
    }

    @Override
    public TierDto getTierById(Long id) {
        Tier tier = tierRepo.findById(id).orElseThrow(() -> new RuntimeException("Tier not found"));
        return UserMapper.userMapper.tierToTierDto(tier);
    }

    @Override
    public MessageToAll deleteTierById(Long id) {
        tierRepo.deleteById(id);
        return new MessageToAll("Success deleted tier");

    }


}
