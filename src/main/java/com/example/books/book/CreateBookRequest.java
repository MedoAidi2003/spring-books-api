package com.example.books.book;

public record CreateBookRequest(String isbn, String title, String author) {

    public Book toEntity(){
        return new Book(this.isbn(), this.title(), this.author());
    }
}
