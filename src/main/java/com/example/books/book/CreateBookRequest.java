package com.example.books.book;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record CreateBookRequest(
    @NotBlank(message = "L'ISBN est obligatoire") 
    @Pattern(regexp = "\\d{13}", message = "L'ISBN doit contenir 13 chiffres")
    String isbn, 
    
    @NotBlank(message = "Le titre est obligatoire") 
    @Size(max = 255, message = "Le titre ne doit pas dépasser 255 caractères")
    String title,

    @NotBlank(message = "L'auteur est obligatoire") 
    @Size(max = 255, message = "L'auteur ne doit pas dépasser 255 caractères")
    String author){

    public Book toEntity(){
        return new Book(this.isbn(), this.title(), this.author());
    }
}
