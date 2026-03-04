package com.anter.anter.dto.admin;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class TermsDto {
    private Long termId;
    private boolean isCach;
    private boolean isTerm30;
    private boolean isTerm60;
}
