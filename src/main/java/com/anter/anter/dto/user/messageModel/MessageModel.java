package com.anter.anter.dto.user.messageModel;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Setter
@Getter

@NoArgsConstructor
public class MessageModel {
    private String token;
    private LocalDate date;

public MessageModel(String token){
    this.token=token;
    this.date = LocalDate.now();
}
}
