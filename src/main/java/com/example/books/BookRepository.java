package com.example.books;

import java.util.List;
import java.util.Optional;

public interface BookRepository {

    List<Book> findAll();
    Optional<Book> findByIsbn(String isbn);
    Book save(Book book);
    Optional<Book> update(String isbn, Book book);
    boolean deleteByIsbn(String isbn);
} 
