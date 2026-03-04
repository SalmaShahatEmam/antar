package com.anter.anter.dto.user.contactUs;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.validation.annotation.Validated;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_EMPTY)
public class ContactUsDto {
    private Long id;
    @NotBlank(message = "FIRST NAME is required and cannot be empty")
    @Size(max = 50, message = "FIRST NAME cannot exceed 50 characters")
    private String firstName;
    @NotBlank(message = "LAST NAME is required and cannot be empty")
    @Size(max = 50, message = "LAST NAME cannot exceed 50 characters")
    private String lastName;
    @NotBlank(message = "COMPANY is required and cannot be empty")
    @Size(max = 50, message = "COMPANY cannot exceed 50 characters")
    private String company;
    @NotBlank(message = "EMAIL is required and cannot be empty")
    @Size(max = 100, message = "EMAIL cannot exceed 100 characters")
    private String email;
    @NotBlank(message = "PHONE is required and cannot be empty")
    @Size(max = 50, message = "PHONE cannot exceed 50 characters")
    private String phone;
    @NotBlank(message = "message is required and cannot be empty")
    @Size(max = 200, message = "message cannot exceed 200 characters")
    private String message;
}

