package com.anter.anter.service.userService.auth.impl;

import com.anter.anter.annotaion.Audited;
import com.anter.anter.config.jwt.TokenHandler;
import com.anter.anter.dto.user.auth.LoginRequest;
import com.anter.anter.dto.user.auth.SignUpRequest;
import com.anter.anter.dto.user.messageModel.MessageModel;
import com.anter.anter.dto.user.messageModel.MessageModelLogin;
import com.anter.anter.jpaRepo.*;
import com.anter.anter.model.users.Account;
import com.anter.anter.model.licences.*;
import com.anter.anter.model.addresses.BillingAddress;
import com.anter.anter.model.addresses.ShippingAddress;
import com.anter.anter.model.role.Role;
import com.anter.anter.model.role.RoleType;
import com.anter.anter.model.users.Terms;
import com.anter.anter.model.users.Tier;
import com.anter.anter.model.users.User;
import com.anter.anter.service.fileService.FileService;
import com.anter.anter.service.userService.auth.AuthService;
import com.anter.anter.setting.exception.*;
import com.anter.anter.util.ConstantString;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDate;
import java.util.Optional;

@Service
public class AuthServiceImpl implements AuthService {
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private UserRepo userRepo;
    @Autowired
    private TokenHandler tokenHandler;
    @Autowired
    private FileService fileService;
    @Autowired
    private TierRepo tierRepo;
    @Autowired
    private BusinessLicenceRepo businessLicenceRepo;
    @Autowired
    private DeaCertificateRepo deaCertificateRepo;
    @Autowired
    private StatePharmacyLicenceRepo statePharmacyLicenceRepo;
    @Autowired
    private ResaleCertificateRepo resaleCertificateRepo;

    @Transactional
    @Override
    @Audited(successActionType = "CREATE",
            failedActionType = "FAILED_CREATE",
            successGetReason = "'Created Account: ' + #signUpRequest.businessName",
            failureGetReason = "'Tried to create Account'")
    public MessageModel signupService(SignUpRequest signUpRequest) throws Exception {
        Optional<User> userCheck = userRepo.findByEmail(signUpRequest.getEmail());
        if (userCheck.isPresent()) throw new SameEmailException(ConstantString.emailState);
        User user = new User();
        user.setEmail(signUpRequest.getEmail());

        user.setPassword(passwordEncoder.encode(signUpRequest.getPassword()));

        Account account = new Account();
        account.setAccountType(signUpRequest.getAccountType());
        account.setBusinessName(signUpRequest.getBusinessName());
        account.setBusinessInfo(signUpRequest.getBusinessInfo());
        account.setPrimaryContactName(signUpRequest.getPrimaryContactName());
        account.setPhoneNumber(signUpRequest.getPhoneNumber());
        account.setBusinessLicenceNumber(signUpRequest.getBusinessLicenceNumber());
        account.setBusinessLicenceExpirationDate(signUpRequest.getBusinessLicenceExpirationDate());
        account.setFederalTaxID(signUpRequest.getFederalTaxID());
        account.setFaxNumber(signUpRequest.getFaxNumber());
        account.setDeaNumber(signUpRequest.getDeaNumber());
        account.setRegistrationDate(LocalDate.now());
        account.setIsAccountStatus(false);
        ShippingAddress shippingAddress = new ShippingAddress();
        shippingAddress.setAddressLine1(signUpRequest.getShippingAddressLine1());
        shippingAddress.setAddressLine2(signUpRequest.getShippingAddressLine2());
        shippingAddress.setCity(signUpRequest.getShippingCity());
        shippingAddress.setState(signUpRequest.getShippingState());
        shippingAddress.setZipCode(signUpRequest.getShippingZipCode());
        shippingAddress.setAccount(account);

        BillingAddress billingAddress = new BillingAddress();
        billingAddress.setAddressLine1(signUpRequest.getBillingAddressLine1());
        billingAddress.setAddressLine2(signUpRequest.getBillingAddressLine2());
        billingAddress.setCity(signUpRequest.getBillingCity());
        billingAddress.setState(signUpRequest.getBillingState());
        billingAddress.setZipCode(signUpRequest.getBillingZipCode());
        billingAddress.setAccount(account);
        account.setShippingAddress(shippingAddress);
        account.setBillingAddress(billingAddress);
        account.setUser(user);


        Terms terms = new Terms();
        terms.setCach(true);
        terms.setTerm30(false);
        terms.setTerm60(false);
        terms.setAccount(account);
        //no tier = 17
        Tier tier = tierRepo.findByTierType("No Tier");
        account.setTier(tier);
        account.setTerms(terms);
        account.setTier(tier);
        user.setAccount(account);
        Role role = new Role();
        String roleName = switch (signUpRequest.getAccountType().toUpperCase()) {
            case ConstantString.pharmacy -> RoleType.ROLE_PHARMACY.name();
            case ConstantString.retailStore -> RoleType.ROLE_RETAIL_STORE.name();
            default -> RoleType.ROLE_ADMIN.name();
        };
        role.setRole(roleName);
        role.setUser(user);
        user.getRoles().add(role);

        userRepo.save(user);
        convertMultiPartFileToBusinessFile(signUpRequest.getBusinessLicence(), account);
        convertMultiPartFileToStatePharmacy(signUpRequest.getStatePharmacyLicence(),
                account);
        convertMultiPartFileToDea(signUpRequest.getDeaCertificate(), account);
        convertMultiPartFileToResale(signUpRequest.getResaleCertificate(), account);

        return new MessageModel("Created account success");

    }

    @Override
    public User checkEmailByToken(String token) {

        String email = tokenHandler.getEmail(token);
        Optional<User> user = userRepo.findByEmail(email);
        return user.get();
    }

    @Override
    public BusinessLicence convertMultiPartFileToBusinessFile(MultipartFile multipartFile, Account account) throws IOException {
        PhotoFile photoFile = fileService.saveFile(multipartFile);
        BusinessLicence businessLicence = new BusinessLicence();
        businessLicence.setAccount(account);
        businessLicence.setPhotoFile(photoFile);
        businessLicenceRepo.save(businessLicence);
        return businessLicence;
    }

    @Override
    public DeaCertificate convertMultiPartFileToDea(MultipartFile multipartFile, Account account) throws IOException {
        if (multipartFile == null) return null;
        PhotoFile photoFile = fileService.saveFile(multipartFile);


        DeaCertificate deaCertificate = new DeaCertificate();
        deaCertificate.setAccount(account);


        deaCertificate.setPhotoFile(photoFile);
        deaCertificateRepo.save(deaCertificate);
        return deaCertificate;
    }

    @Override
    public StatePharmacyLicence convertMultiPartFileToStatePharmacy(MultipartFile multipartFile, Account account) throws IOException {
        if (multipartFile == null) return null;
        PhotoFile photoFile = fileService.saveFile(multipartFile);
        StatePharmacyLicence statePharmacyLicence = new StatePharmacyLicence();
        statePharmacyLicence.setAccount(account);
        statePharmacyLicence.setPhotoFile(photoFile);
        statePharmacyLicenceRepo.save(statePharmacyLicence);
        return statePharmacyLicence;
    }

    @Override
    public ResaleCertificate convertMultiPartFileToResale(MultipartFile multipartFile, Account account) throws IOException {
        PhotoFile photoFile = fileService.saveFile(multipartFile);
        ResaleCertificate resaleCertificate = new ResaleCertificate();
        resaleCertificate.setAccount(account);
        resaleCertificate.setPhotoFile(photoFile);
        resaleCertificateRepo.save(resaleCertificate);
        return resaleCertificate;
    }

    @Audited(successActionType = "login",
            failedActionType = "FAILED_login",
            successGetReason = "'Login: ' + #loginRequest.email",
            failureGetReason = "'Tried to Login' + #loginRequest.email")
    @Override
    public MessageModelLogin loginService(LoginRequest loginRequest) throws Exception {
        Optional<User> user = userRepo.findByEmail(loginRequest.getEmail());
        if (user.isEmpty()) throw new EmailNotFoundException("Don\'t found your email");

        if (user.get().getAccount().getBusinessLicenceExpirationDate().isBefore(LocalDate.now())) {
            throw new LicenceExpirationDateException("Expired licence");
        }

        if (user.get().getAccount().getIsAccountStatus()) {
            boolean pass = passwordEncoder.matches(loginRequest.getPass(), user.get().getPassword());
            if (pass) {
                String token = tokenHandler.createKey(user.get());
                user.get().setCurrentToken(token);
                userRepo.save(user.get());
                return new MessageModelLogin(token, "Successful Login", user.get().getAccount().getPrimaryContactName());
            } else {
                throw new WrongPasswordException("The password used incorrect,Please try again");
            }
        } else {
            throw new EmailNotActiveException("This account is pending approval!");
        }


    }
}