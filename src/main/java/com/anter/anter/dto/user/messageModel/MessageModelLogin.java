package com.anter.anter.dto.user.messageModel;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Setter
@Getter

@NoArgsConstructor
public class MessageModelLogin {
    private String token;
    private String message;
    private String name;
    private LocalDate date;

    public MessageModelLogin(String token,String message,String name){
        this.token=token;
        this.message = message;
        this.name = name;
        this.date = LocalDate.now();
    }
}