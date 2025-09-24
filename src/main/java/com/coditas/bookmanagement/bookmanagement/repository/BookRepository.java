package com.coditas.bookmanagement.bookmanagement.repository;

import com.coditas.bookmanagement.bookmanagement.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book, Long> {
}
