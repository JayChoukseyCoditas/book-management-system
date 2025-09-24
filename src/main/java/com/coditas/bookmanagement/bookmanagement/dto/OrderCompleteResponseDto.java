package com.coditas.bookmanagement.bookmanagement.dto;

import com.coditas.bookmanagement.bookmanagement.entity.Status;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class OrderCompleteResponseDto {

    private Long orderId;
    private Long userId;
    private String books;
    private BigDecimal totalPrice;
    private Status status;
}
