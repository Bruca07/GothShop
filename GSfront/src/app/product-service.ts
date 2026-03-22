import { HttpClient } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';
import { Product } from '../model/entities';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root',
})
export class ProductService {
  private apiUrl="http://localhost:8080/api/products"

  http= inject(HttpClient);

  // facciamo il get: recupero un vettore di prodotti.

  findAll():Observable<Product[]>{
    return this.http.get<Product[]>(this.apiUrl);
  }

  // facciamo il get per leggere l'ID dei prodotti 
  findById(id:number):Observable<Product>{
    return this.http.get<Product>(this.apiUrl+"/"+id);
  }

  //adesso facciamo il post per inserire il prodotto.
  save(product:Product):Observable<Product>{
    return this.http.post<Product>(this.apiUrl,product);
  }

  // facciamo il put, l'aggiornamento dei prodotti.
  update(product:Product):Observable<Product>{
    return this.http.put<Product>(this.apiUrl,product);
  }
  // Adesso facciamo il delete dei prodotti 
  delete(id:number):Observable<void>{
    return this.http.delete<void>(this.apiUrl+"/"+id);
  }
  // adesso fare un filtraggio per ricercare i prodotti negli ultimi 10 giorni 
  findRecent(): Observable<Product[]> {
    return this.http.get<Product[]>(this.apiUrl + "/recent");
  }

  //adesso facciamo il metodo per cercare i prodotti disponibili
  findInStock(): Observable<Product[]> {
    return this.http.get<Product[]>(this.apiUrl + "/inStock");
  }

}