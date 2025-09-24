package com.coditas.bookmanagement.bookmanagement.service;

import com.coditas.bookmanagement.bookmanagement.dto.OrderCompleteResponseDto;
import com.coditas.bookmanagement.bookmanagement.dto.OrderCreateRequestDto;
import com.coditas.bookmanagement.bookmanagement.entity.Book;
import com.coditas.bookmanagement.bookmanagement.entity.Orders;
import com.coditas.bookmanagement.bookmanagement.entity.Status;
import com.coditas.bookmanagement.bookmanagement.entity.Users;
import com.coditas.bookmanagement.bookmanagement.repository.BookRepository;
import com.coditas.bookmanagement.bookmanagement.repository.OrdersRepository;
import com.coditas.bookmanagement.bookmanagement.repository.UsersRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

@Service
public class OrdersService {

    private final OrdersRepository ordersRepository;
    private final BookRepository bookRepository;
    private final UsersRepository usersRepository;

    @Autowired
    public OrdersService(OrdersRepository ordersRepository,
                         BookRepository bookRepository,
                         UsersRepository usersRepository) {
        this.ordersRepository = ordersRepository;
        this.bookRepository = bookRepository;
        this.usersRepository = usersRepository;
    }


    public ResponseEntity<OrderCompleteResponseDto> makeOrder(OrderCreateRequestDto orderDetails) {

        // Calculating total price of all books
        HashMap<Long, BigDecimal> bookPriceMap = new HashMap<>();

        for(Long id: orderDetails.getBooks()){
            Book currentBook = bookRepository.getById(id);
            bookPriceMap.put(id, currentBook.getPrice());
        }

        BigDecimal totalPrice = BigDecimal.valueOf(0);

        for(Map.Entry<Long, BigDecimal> entry : bookPriceMap.entrySet()){
            totalPrice = totalPrice.add(entry.getValue());
        }

        // Finding the associated user
        Users user = usersRepository.findById(orderDetails.getUserId()).orElseThrow();

        Orders newOrder = Orders.builder()
                .user(user)
                .books(orderDetails.getBooks().toString())
                .totalPrice(totalPrice)
                .status(Status.COMPLETED)
                .build();

        Orders savedOrder = ordersRepository.save(newOrder);

        OrderCompleteResponseDto dto = OrderCompleteResponseDto.builder()
                .orderId(savedOrder.getOrderId())
                .userId(savedOrder.getUser().getId())
                .books(savedOrder.getBooks())
                .totalPrice(savedOrder.getTotalPrice())
                .status(savedOrder.getStatus())
                .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(dto);
    }
}
