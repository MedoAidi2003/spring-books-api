package com.example.books.book;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Pattern;

import java.net.URI;
import java.util.List;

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
    public List<BookResponse> getBooks(){
        return bookService.findAll();
    }
    @GetMapping("/{isbn}")
    public ResponseEntity<BookResponse> getBookByIsbn(
            @PathVariable 
            @Pattern(regexp = IsbnFormat.REGEXP, message = IsbnFormat.MESSAGE)
            String isbn) {
        return bookService.findByIsbn(isbn)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }
    @PostMapping
    public ResponseEntity<BookResponse> createBook(@Valid @RequestBody CreateBookRequest bookReq) {
        BookResponse newBookRes = bookService.create(bookReq);
        URI location = URI.create("/books/"+newBookRes.isbn());
        return ResponseEntity.created(location).body(newBookRes);
    }
    @PutMapping("/{isbn}")
    public ResponseEntity<BookResponse> updateBook(
            @PathVariable 
            @Pattern(regexp = IsbnFormat.REGEXP, message = IsbnFormat.MESSAGE)
            String isbn,
            @Valid 
            @RequestBody 
            UpdateBookRequest bookReq) {
        return bookService.update(isbn,bookReq)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }
    @DeleteMapping("/{isbn}")
    public ResponseEntity<Void> deleteBook(
            @PathVariable 
            @Pattern(regexp = IsbnFormat.REGEXP, message = IsbnFormat.MESSAGE)
            String isbn){
        return bookService.deleteByIsbn(isbn) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
    
    
}
