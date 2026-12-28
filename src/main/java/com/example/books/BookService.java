package com.example.books;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
@Transactional(readOnly = true)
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
    @Transactional
    public Book save(Book book){
        return repo.save(book);
    }
    @Transactional
    public Optional<Book> update(String isbn, Book book){
        return repo.findByIsbn(isbn)
            .map(bookFound -> {
                bookFound.setAuthor(book.getAuthor());
                bookFound.setTitle(book.getTitle());
                return bookFound;
            });
    }
    @Transactional
    public boolean deleteByIsbn(String isbn) {
        return repo.findByIsbn(isbn)
            .map(book -> {
                repo.delete(book);
                return true;
            })
            .orElse(false);
    }
}
