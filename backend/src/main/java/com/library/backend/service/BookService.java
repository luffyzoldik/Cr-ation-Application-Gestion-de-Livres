package com.library.backend.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.library.backend.model.Book;
import com.library.backend.repository.BookRepository;

@Service
public class BookService {

    // Utilisation de 'final' pour l'immutabilité
    private final BookRepository repository;

    // Injection par constructeur
    public BookService(BookRepository repository) {
        this.repository = repository;
    }

    public List<Book> fetchAll() {
        return repository.findAll();
    }

    public Optional<Book> fetchOne(Long id) {
        return repository.findById(id);
    }

    public Book create(Book newBook) {
        return repository.save(newBook);
    }

    public Book modify(Long id, Book info) {
        Optional<Book> found = repository.findById(id);
        
        if (found.isPresent()) {
            Book existing = found.get();
            existing.setBookTitle(info.getBookTitle());
            existing.setAuthorName(info.getAuthorName());
            existing.setPublishDate(info.getPublishDate());
            existing.setGenre(info.getGenre());
            return repository.save(existing);
        }
        return null; // Retourne null si pas trouvé
    }

    public boolean remove(Long id) {
        try {
            repository.deleteById(id);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}