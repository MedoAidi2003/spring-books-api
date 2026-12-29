package com.example.books.book;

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
    public List<BookResponse> findAll(){
        return repo.findAll().stream().map(b -> BookResponse.from(b)).toList();
    }
    public Optional<BookResponse> findByIsbn(String isbn){
        return repo.findByIsbn(isbn).map(b -> BookResponse.from(b));
    }
    @Transactional
    public BookResponse create(CreateBookRequest bookReq){
        return BookResponse.from(repo.save(bookReq.toEntity()));
    }
    @Transactional
    public Optional<BookResponse> update(String isbn, UpdateBookRequest bookReq){
        return repo.findByIsbn(isbn)
            .map(bookFound -> {
                bookFound.setAuthor(bookReq.author());
                bookFound.setTitle(bookReq.title());
                return BookResponse.from(bookFound);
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
