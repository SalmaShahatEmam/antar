package com.anter.anter.dto.admin;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;



@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class AllUsersDto {
    private Long id;
    private String email;
    private AccountDto account;
}
