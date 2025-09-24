package com.coditas.bookmanagement.bookmanagement.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UsersCreateRequestDto {

    @NotBlank(message = "Name field cannot be null")
    private String name;

    @Email(message = "Please enter valid email")
    @NotBlank(message = "Email field cannot be empty")
    private String email;

    @NotBlank(message = "Password field cannot be null")
    private String password;
}
