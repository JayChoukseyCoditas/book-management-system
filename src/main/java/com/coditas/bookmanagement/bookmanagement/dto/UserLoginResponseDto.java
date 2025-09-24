package com.coditas.bookmanagement.bookmanagement.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UserLoginResponseDto {

    private String name;
    private String email;
    private String jwt;
}
