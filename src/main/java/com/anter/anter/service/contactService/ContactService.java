package com.anter.anter.service.contactService;

import com.anter.anter.dto.user.contactUs.ContactUsDto;
import com.anter.anter.dto.user.messageModel.MessageToAll;

public interface ContactService {
    MessageToAll addContactS(ContactUsDto contactUsDto);
}
