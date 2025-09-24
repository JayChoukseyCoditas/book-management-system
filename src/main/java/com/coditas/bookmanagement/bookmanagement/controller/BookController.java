package com.coditas.bookmanagement.bookmanagement.controller;

import com.coditas.bookmanagement.bookmanagement.dto.BookCreateRequestDto;
import com.coditas.bookmanagement.bookmanagement.dto.BookResponseDto;
import com.coditas.bookmanagement.bookmanagement.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/book")
public class BookController {

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @Autowired
    BookService bookService;

    @PostMapping
    public ResponseEntity<BookResponseDto> createBook(@RequestBody BookCreateRequestDto book){
        return bookService.createBook(book);
    }

    @GetMapping
    public ResponseEntity<List<BookResponseDto>> getBooks(){
        return bookService.getBooks();
    }
}
