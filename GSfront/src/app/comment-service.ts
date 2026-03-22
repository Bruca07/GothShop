import { HttpClient } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Comment } from '../model/entities';

@Injectable({
  providedIn: 'root',
})
export class CommentService {
  private apiUrl = 'http://localhost:8080/api/comments';

  http = inject(HttpClient);

  // facciamo il recupero di tutti i commenti quindi un get.
  findAll() {
    return this.http.get(this.apiUrl);
  }
  // facciamo il get per leggere l'ID dei commenti.
  findById(id: number):Observable<Comment> {
    return this.http.get<Comment>(this.apiUrl + '/' + id);
  }
  //facciamo un get per leggere i commenti più recenti
  findRecent(): Observable<Comment[]>{
    return this.http.get<Comment[]>(this.apiUrl + '/recent');
  }
  //facciamo un get per leggere i punteggi.
  

  // facciamo l'inserimento di un nuovo commento post
  save(comment: Comment):Observable<Comment> {
    return this.http.post<Comment>(this.apiUrl, comment);
  }

  //Leggiamo i commenti per punteggio
  findByScore(score: number): Observable<Comment[]> {
    return this.http.get<Comment[]>(this.apiUrl + '/score/' + score);
  }
  findByProduct(productId: number): Observable<Comment[]> {
  return this.http.get<Comment[]>(this.apiUrl + '/product/' + productId);
}










}
