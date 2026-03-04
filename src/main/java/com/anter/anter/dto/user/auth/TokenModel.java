package com.anter.anter.dto.user.auth;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Setter
@Getter
@NoArgsConstructor
public class TokenModel {
    private String token;
    private LocalDateTime dateTime;
    public TokenModel (String token){
        this.token = token;
        this.dateTime = LocalDateTime.now();
    }
}
