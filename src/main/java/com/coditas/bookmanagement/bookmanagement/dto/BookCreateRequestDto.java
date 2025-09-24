package com.coditas.bookmanagement.bookmanagement.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class BookCreateRequestDto {

    @NotBlank(message = "Title field cannot be null")
    private String title;

    @NotBlank(message = "Author field cannot be null")
    private String author;

    @NotBlank(message = "Category field cannot be null")
    private String category;

    @NotNull(message = "Price cannot be null")
    private BigDecimal price;
}
