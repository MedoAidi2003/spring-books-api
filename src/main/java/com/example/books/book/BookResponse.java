package com.example.books.book;

public record BookResponse(String isbn, String title, String author) {

    public static BookResponse from(Book book){
        return new BookResponse(book.getIsbn(), book.getTitle(), book.getAuthor());
    }
}