package com.library.backend.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.library.backend.model.Book;
import com.library.backend.service.BookService;

@RestController
@RequestMapping("/v1/books")
@CrossOrigin(origins = "*") 
public class BookController {

    private final BookService service;

    // Injection Constructeur
    public BookController(BookService service) {
        this.service = service;
    }

    @GetMapping
    public List<Book> getList() {
        // Retourne directement la liste (Spring gère le JSON automatiquement)
        return service.fetchAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Book> getSingle(@PathVariable Long id) {
        return service.fetchOne(id)
                .map(book -> ResponseEntity.ok(book))
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

    @PostMapping
    public ResponseEntity<Book> add(@RequestBody Book book) {
        Book result = service.create(book);
        return new ResponseEntity<>(result, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Book> edit(@PathVariable Long id, @RequestBody Book book) {
        Book updated = service.modify(id, book);
        
        if (updated != null) {
            return ResponseEntity.ok(updated);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> kill(@PathVariable Long id) {
        boolean isDeleted = service.remove(id);
        
        if (isDeleted) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }
}