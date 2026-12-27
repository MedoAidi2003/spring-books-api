package com.example.books;

import java.util.List;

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
}
