package com.library.backend.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "library_books")
@Data
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Renommage des variables
    private String bookTitle;
    
    private String authorName;
    
    private Integer publishDate;
    
    private String genre;
    
    public Book() {}

    public Book(String bookTitle, String authorName, Integer publishDate, String genre) {
        this.bookTitle = bookTitle;
        this.authorName = authorName;
        this.publishDate = publishDate;
        this.genre = genre;
    }
}