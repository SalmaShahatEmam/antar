package com.anter.anter.service.contactService.impl;

import com.anter.anter.dto.user.contactUs.ContactUsDto;
import com.anter.anter.dto.user.messageModel.MessageToAll;
import com.anter.anter.mapper.ContactUsMapper;
import com.anter.anter.model.users.ContactUs;
import com.anter.anter.jpaRepo.ContactUsRepo;
import com.anter.anter.service.contactService.ContactService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ContactServiceImpl implements ContactService {
@Autowired
private ContactUsRepo contactUsRepo;
@Autowired
private ContactUsMapper contactUsMapper;
    @Override
    public MessageToAll addContactS(ContactUsDto contactUsDto) {
        try{
        ContactUs contactUs =  contactUsMapper.toCore(contactUsDto);
           contactUsRepo.save(contactUs);
           return new MessageToAll<>("Thanks");
        }catch (Exception e){
            throw new RuntimeException(e.getMessage());
        }
    }
}
