import { HttpClient } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';
import { Artist } from '../model/entities';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root',
})
export class ArtistService {
  private apiUrl="http://localhost:8080/api/artists"


  http= inject(HttpClient);

  findAll():Observable<Artist[]>{
      return this.http.get<Artist[]>(this.apiUrl);
    }
  
    // facciamo il get per leggere l'ID degli artisti
    findById(id:number):Observable<Artist>{
      return this.http.get<Artist>(this.apiUrl+"/"+id);
    }
  
    //adesso facciamo il post per inserire l'artista
    save(artist:Artist):Observable<Artist>{
      return this.http.post<Artist>(this.apiUrl,artist);
    }
  
    // facciamo il put, l'aggiornamento degli artisti
    update(artist:Artist):Observable<Artist>{
      return this.http.put<Artist>(this.apiUrl,artist);
    }
    // Adesso facciamo il delete degli artisti
    delete(id:number):Observable<void>{
      return this.http.delete<void>(this.apiUrl+"/"+id);
    }

    //Adesso facciamo la ricerca per il nome dell'artista.
    findByName(name:string):Observable<Artist[]>{
      return this.http.get<Artist[]>(this.apiUrl+"/name/"+name);
    }
  
}
