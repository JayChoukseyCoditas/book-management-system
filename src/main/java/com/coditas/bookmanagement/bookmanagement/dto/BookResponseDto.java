package com.coditas.bookmanagement.bookmanagement.dto;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class BookResponseDto {
    private Long id;
    private String title;
    private String author;
    private String category;
    private BigDecimal price;
}
