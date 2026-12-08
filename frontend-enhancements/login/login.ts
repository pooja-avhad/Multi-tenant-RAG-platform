import {
  Component,
  inject,
  ChangeDetectorRef
} from '@angular/core';

import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { HttpClient } from '@angular/common/http';
import { Router, RouterLink } from '@angular/router';
import { timeout, finalize } from 'rxjs';

interface LoginResponse {
  message: string;
  token: string;
  tokenType: string;
  name: string;
  email: string;
  role: string;
}

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [
    CommonModule,
    FormsModule,
    RouterLink
  ],
  templateUrl: './login.html',
  styleUrl: './login.scss'
})
export class Login {

  private http = inject(HttpClient);
  private router = inject(Router);
  private cdr = inject(ChangeDetectorRef);

  email = '';
  password = '';

  showPassword = false;
  isLoading = false;
  errorMessage = '';

  togglePassword(): void {
    this.showPassword = !this.showPassword;
  }

  login(): void {

    if (this.isLoading) {
      return;
    }

    this.errorMessage = '';

    if (!this.email.trim() || !this.password) {
      this.errorMessage =
        'Please enter your email and password.';
      return;
    }

    const emailPattern = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;

    if (!emailPattern.test(this.email.trim())) {
      this.errorMessage =
        'Please enter a valid email address.';
      return;
    }

    this.isLoading = true;

    const loginData = {
      email: this.email.trim(),
      password: this.password
    };

    this.http.post<LoginResponse>(
      'http://localhost:8080/api/auth/login',
      loginData
    ).pipe(

      timeout(15000),

      finalize(() => {
        this.isLoading = false;
        this.cdr.markForCheck();
      })

    ).subscribe({

      next: (response) => {

        sessionStorage.setItem(
          'token', response.token
        );

        sessionStorage.setItem(
          'name', response.name
        );

        sessionStorage.setItem(
          'email', response.email
        );

        sessionStorage.setItem(
          'role', response.role
        );

        this.password = '';

        this.cdr.markForCheck();

        this.router.navigate(['/dashboard']);
      },

      error: (error) => {

        if (error.name === 'TimeoutError') {

          this.errorMessage =
            'Server response timed out. Please try again.';

        } else if (error.status === 401) {

          this.errorMessage =
            'Invalid credentials or account disabled.';

        } else if (error.status === 0) {

          this.errorMessage =
            'Unable to connect to the server.';

        } else {

          this.errorMessage =
            'Login failed. Please try again.';
        }

        this.cdr.markForCheck();
      }
    });
  }
}