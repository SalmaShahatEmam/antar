package com.anter.anter.controller.contactController;

import com.anter.anter.dto.user.contactUs.ContactUsDto;
import com.anter.anter.dto.user.messageModel.MessageToAll;
import com.anter.anter.service.contactService.ContactService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/contact")
public class ContactController {


    @Autowired
    private ContactService contactService;

    @PostMapping("/add")
    public ResponseEntity<MessageToAll> addContact(@Valid @RequestBody ContactUsDto contactUsDto){
        return ResponseEntity.created(URI.create("/contact/add")).body(contactService.addContactS(contactUsDto));

    }
}
