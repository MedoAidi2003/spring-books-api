package com.example.books;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

@Service
public class BookService {
    
    private final BookRepository repo;

    public BookService(BookRepository repo){
        this.repo=repo;
    }
    public List<Book> findAll(){
        return repo.findAll();
    }
    public Optional<Book> findByIsbn(String isbn){
        return repo.findByIsbn(isbn);
    }
    public Book save(Book book){
        return repo.save(book);
    }
    public Optional<Book> update(String isbn, Book book){
        return repo.findByIsbn(isbn)
            .map(bookFound -> {
                bookFound.setAuthor(book.getAuthor());
                bookFound.setTitle(book.getTitle());
                return repo.save(bookFound);
            });
    }
    public boolean deleteByIsbn(String isbn) {
        return repo.findByIsbn(isbn)
            .map(book -> {
                repo.delete(book);
                return true;
            })
            .orElse(false);
    }
}
