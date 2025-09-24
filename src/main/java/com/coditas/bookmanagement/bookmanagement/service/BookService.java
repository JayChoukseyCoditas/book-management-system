package com.coditas.bookmanagement.bookmanagement.service;

import com.coditas.bookmanagement.bookmanagement.dto.BookCreateRequestDto;
import com.coditas.bookmanagement.bookmanagement.dto.BookResponseDto;
import com.coditas.bookmanagement.bookmanagement.entity.Book;
import com.coditas.bookmanagement.bookmanagement.repository.BookRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BookService {

    BookRepository bookRepository;

    @Autowired
    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public ResponseEntity<List<BookResponseDto>> getBooks(){
        List<Book> savedBooks = bookRepository.findAll();

        List<BookResponseDto> responseDto = new ArrayList<>();

        for(Book savedBook : savedBooks){
            BookResponseDto dto = BookResponseDto.builder()
                    .id(savedBook.getId())
                    .title(savedBook.getTitle())
                    .author(savedBook.getAuthor())
                    .category(savedBook.getCategory())
                    .price(savedBook.getPrice())
                    .build();

            responseDto.add(dto);
        }

        return ResponseEntity.status(HttpStatus.OK).body(responseDto);
    }

    @Transactional
    public ResponseEntity<BookResponseDto> createBook(BookCreateRequestDto book){
        Book newBook = Book.builder()
                .title(book.getTitle())
                .author(book.getAuthor())
                .category(book.getCategory())
                .price(book.getPrice())
                .build();

        Book savedBook = bookRepository.save(newBook);

        BookResponseDto dto = BookResponseDto.builder()
                .id(savedBook.getId())
                .title(savedBook.getTitle())
                .author(savedBook.getAuthor())
                .category(savedBook.getCategory())
                .price(savedBook.getPrice())
                .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(dto);
    }
}
