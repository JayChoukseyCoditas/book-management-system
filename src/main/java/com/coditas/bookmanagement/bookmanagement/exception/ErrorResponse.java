package com.coditas.bookmanagement.bookmanagement.exception;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ErrorResponse {
    private int statusCode;
    private String errorMessage;
    private LocalDateTime time;
}
