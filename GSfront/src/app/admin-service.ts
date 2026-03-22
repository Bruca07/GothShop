import { inject, Injectable, signal } from '@angular/core';
import { Observable, tap } from 'rxjs';
import { Admin } from '../model/entities';
import { HttpClient } from '@angular/common/http';
import { Router } from '@angular/router';

@Injectable({
  providedIn: 'root',
})
export class AdminService {
   http = inject(HttpClient);
  router = inject(Router);

  private _loggedAdmin = signal<Admin | null>(this.getAdminFromStorage());
  loggedAdmin = this._loggedAdmin.asReadonly();

  private getAdminFromStorage(): Admin | null {
    const token = localStorage.getItem('token');
    if (!token) return null;
    return this.tokenToAdmin(token);
  }

  private tokenToAdmin(token: string): Admin | null {
    try {
      const payload = JSON.parse(atob(token.split('.')[1]));
      return {
        id: payload.id,
        username: payload.username,
      };
    } catch (e) {
      return null;
    }
  }

  public doLogin(username: string, password: string): Observable<any> {
    return this.http.post('http://localhost:8080/api/admins/login', { username, password })
      .pipe(tap((json: any) => {
        const token = json.token;
        localStorage.setItem('token', token);
        this._loggedAdmin.set(this.tokenToAdmin(token));
        this.router.navigate(['/']);
      }));
  }

  public doLogout(): void {
    localStorage.removeItem('token');
    this._loggedAdmin.set(null);
    this.router.navigate(['/login']);
  }
}

