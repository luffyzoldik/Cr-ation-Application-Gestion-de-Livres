import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

// 1. On récupère les informations d'un livre (id, titre, auteur, date de publication, genre)
export interface Book {
  id?: number;
  bookTitle: string;    
  authorName: string;   
  publishDate: number;  
  genre: string;        
}

@Injectable({
  providedIn: 'root'
})
export class BookService {
  
  // 2. On met à jour l'URL 
  private apiUrl = 'http://localhost:8080/v1/books';

  constructor(private http: HttpClient) { }

  getBooks(): Observable<Book[]> {
    return this.http.get<Book[]>(this.apiUrl);
  }

  addBook(book: Book): Observable<Book> {
    return this.http.post<Book>(this.apiUrl, book);
  }

  deleteBook(id: number): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/${id}`);
  }

  updateBook(id: number, book: Book): Observable<Book> {
    return this.http.put<Book>(`${this.apiUrl}/${id}`, book);
  }
}