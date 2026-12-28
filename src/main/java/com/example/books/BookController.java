package com.example.books;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;
import java.util.List;
import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;





@RestController
@RequestMapping("/books")
public class BookController {
    
    private final BookService bookService;

    public BookController(BookService bookService){
        this.bookService=bookService;
    }
    @GetMapping
    public List<Book> getBooks(){
        return bookService.findAll();
    }
    @GetMapping("/{isbn}")
    public ResponseEntity<Book> getBookByIsbn(@PathVariable String isbn) {
        Optional<Book> book = bookService.findByIsbn(isbn);
        return book.isEmpty() ? ResponseEntity.notFound().build() : ResponseEntity.ok(book.get());
    }
    @PostMapping
    public ResponseEntity<Book> createBook(@RequestBody Book book) {
        Book newBook = bookService.save(book);
        URI location = URI.create("/books/"+newBook.getIsbn());
        return ResponseEntity.created(location).body(newBook);
    }
    @PutMapping("/{isbn}")
    public ResponseEntity<Book> updateBook(@PathVariable String isbn, @RequestBody Book book) {
        if (!isbn.equals(book.getIsbn())) {
            return ResponseEntity.badRequest().build();
        }
        Optional<Book> updatedBook = bookService.update(isbn,book);
        return updatedBook.isEmpty() ? ResponseEntity.notFound().build() : ResponseEntity.ok(updatedBook.get());
    }
    @DeleteMapping("/{isbn}")
    public ResponseEntity<Void> deleteBook(@PathVariable String isbn){
        return bookService.deleteByIsbn(isbn) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
    
    
}
