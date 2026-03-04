package com.anter.anter.dto.user.messageModel;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class MessageToAll<T> {
    private String message;
    private T data;
    private LocalDate date;

    public MessageToAll(String message, T data) {
        this.message = message;
        this.date = LocalDate.now();
        this.data = data;

    }
    public MessageToAll(String message) {
        this.message = message;
        this.date = LocalDate.now();


    }
}
