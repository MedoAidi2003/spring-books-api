package com.example.books.book;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UpdateBookRequest(
    @NotBlank(message="Le titre est obligatoire") 
    @Size(max=255, message = "Le titre ne doit pas dépasser 255 caractères")
    String title, 

    @NotBlank(message="L'auteur est obligatoire") 
    @Size(max=255, message = "L'auteur' ne doit pas dépasser 255 caractères")
    String author) {}
