package com.anter.anter.dto.user.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.http.HttpStatus;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class ExceptionValidationModel {
    private HttpStatus httpStatus;
    private String fieldName;
private String message;
}
