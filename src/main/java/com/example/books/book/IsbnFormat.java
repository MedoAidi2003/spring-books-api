package com.example.books.book;

final class IsbnFormat {

    static final String REGEXP = "\\d{13}";
    static final String MESSAGE = "L'ISBN doit contenir 13 chiffres";

    private IsbnFormat() {}
}