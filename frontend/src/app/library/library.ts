import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Book, BookService } from '../book';

@Component({
  selector: 'app-book-list',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './library.html',
  styleUrl: './library.css'
})
export class BookListComponent implements OnInit {

  books: Book[] = [];
  
  // Variable pour savoir si on est en train de modifier ou d'ajouter
  isEditing: boolean = false;

  newBook: Book = {
    bookTitle: '',
    authorName: '',
    publishDate: 2024,
    genre: ''
  };

  constructor(private bookService: BookService) {}

  ngOnInit(): void {
    this.loadBooks();
  }

  loadBooks() {
    this.bookService.getBooks().subscribe(data => {
      this.books = data;
    });
  }

  // Cette fonction gère SOIT l'ajout, SOIT la modification
  onSaveBook() {
    if (this.isEditing && this.newBook.id) {
      // MODE MODIFICATION
      this.bookService.updateBook(this.newBook.id, this.newBook).subscribe(() => {
        this.loadBooks();
        this.resetForm(); // On vide et on quitte le mode édition
      });
    } else {
      // MODE AJOUT
      this.bookService.addBook(this.newBook).subscribe(() => {
        this.loadBooks();
        this.resetForm();
      });
    }
  }

  // 1. Quand on clique sur le bouton "Modifier" (Crayon)
  onEditBook(book: Book) {
    this.isEditing = true;
    // On copie les données du livre dans le formulaire
    // {...book} permet de créer une copie pour ne pas modifier le tableau en direct
    this.newBook = { ...book }; 
    
    // Petit scroll vers le haut pour voir le formulaire
    window.scrollTo({ top: 0, behavior: 'smooth' });
  }

  // 2. Quand on clique sur "Supprimer"
  onDeleteBook(id?: number) {
    if (id) {
      if(confirm("Veux-tu vraiment supprimer ce livre ?")) {
        this.bookService.deleteBook(id).subscribe(() => {
          this.loadBooks();
          // Si on supprimait le livre qu'on était en train d'éditer, on reset
          if (this.newBook.id === id) {
            this.resetForm();
          }
        });
      }
    }
  }

  // 3. Bouton Annuler (pour vider le formulaire)
  resetForm() {
    this.isEditing = false;
    this.newBook = { 
      bookTitle: '', 
      authorName: '', 
      publishDate: 2024, 
      genre: '' 
    };
  }
}