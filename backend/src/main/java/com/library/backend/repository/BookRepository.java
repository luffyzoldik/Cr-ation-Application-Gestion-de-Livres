package com.library.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.library.backend.model.Book;
import java.util.List;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
    // J'ajoute une signature de méthode optionnelle pour différencier le fichier
    List<Book> findByAuthorName(String authorName);
}