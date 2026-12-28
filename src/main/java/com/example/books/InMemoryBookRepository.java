package com.example.books;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

@Repository
public class InMemoryBookRepository implements BookRepository {

    private final List<Book> books = new ArrayList<>(List.of(
            new Book("123456", "titre 1", "author 1"),
            new Book("123457", "titre 2", "author 2")
    ));

    @Override
    public List<Book> findAll() {
        return List.copyOf(books);
    }
    @Override 
    public Optional<Book> findByIsbn(String isbn){
        return books.stream().filter(b -> b.getIsbn().equals(isbn)).findFirst();
    }
    @Override
    public Book save(Book book){
        books.add(book);
        return book;
    }
    @Override
    public Optional<Book> update(String isbn, Book book){
        for (int i=0 ; i<books.size() ; i++) {
            if(books.get(i).getIsbn().equals(isbn)){
                books.set(i,book);
                return Optional.of(book);
            }            
        }
        return Optional.empty();

    }
    @Override
    public boolean deleteByIsbn(String isbn){
        return books.removeIf(b -> b.getIsbn().equals(isbn));
    }
}
