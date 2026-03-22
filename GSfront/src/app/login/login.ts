import { Component, inject, signal } from '@angular/core';
import { Router } from '@angular/router';
import { AdminService } from '../admin-service';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-login',
  imports: [FormsModule],
  templateUrl: './login.html',
  styleUrl: './login.css',
})
export class Login {
  adminService = inject(AdminService);
  router = inject(Router);

  username = signal<string>('');
  password = signal<string>('');
  errorMessage = signal<string>('');

  login() {
    this.errorMessage.set('');
    this.adminService.doLogin(this.username(), this.password()).subscribe({
      next: () => {
        this.router.navigate(['/']); // dopo il login torna alla home
      },
      error: (err) => {
        console.log(err);
        this.errorMessage.set('Login failed: check your credentials.');
      }
    });
  }
}
