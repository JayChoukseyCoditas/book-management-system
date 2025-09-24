package com.coditas.bookmanagement.bookmanagement.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class OrderCreateRequestDto {

    @NotNull(message = "User Id cannot be empty")
    private Long userId;

    @NotNull(message = "At least choose one book")
    private List<Long> books;
}
