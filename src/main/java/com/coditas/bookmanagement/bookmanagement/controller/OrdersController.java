package com.coditas.bookmanagement.bookmanagement.controller;

import com.coditas.bookmanagement.bookmanagement.dto.OrderCompleteResponseDto;
import com.coditas.bookmanagement.bookmanagement.dto.OrderCreateRequestDto;
import com.coditas.bookmanagement.bookmanagement.service.OrdersService;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/order")
public class OrdersController {

    OrdersService ordersService;

    @Autowired
    public OrdersController(OrdersService ordersService) {
        this.ordersService = ordersService;
    }

    @PostMapping
    public ResponseEntity<OrderCompleteResponseDto> makeOrder(@RequestBody OrderCreateRequestDto orderDetails){
        return ordersService.makeOrder(orderDetails);
    }
}
