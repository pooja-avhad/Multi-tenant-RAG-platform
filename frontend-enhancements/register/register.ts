import { Component, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { HttpClient } from '@angular/common/http';
import { Router, RouterLink } from '@angular/router';

interface RegisterResponse {
  message: string;
  name: string;
  email: string;
  role: string;
}

@Component({
  selector: 'app-register',
  standalone: true,
  imports: [
    CommonModule,
    FormsModule,
    RouterLink
  ],
  templateUrl: './register.html',
  styleUrl: './register.scss'
})
export class Register {

  private http = inject(HttpClient);
  private router = inject(Router);

  name = '';
  email = '';
  password = '';
  confirmPassword = '';

  showPassword = false;
  showConfirmPassword = false;

  isLoading = false;
  errorMessage = '';
  successMessage = '';

  togglePassword(): void {
    this.showPassword = !this.showPassword;
  }

  toggleConfirmPassword(): void {
    this.showConfirmPassword =
      !this.showConfirmPassword;
  }

  register(): void {

    if (this.isLoading || this.successMessage) {
      return;
    }

    this.errorMessage = '';
    this.successMessage = '';

    // Required Field Validation

    if (
      !this.name.trim() ||
      !this.email.trim() ||
      !this.password ||
      !this.confirmPassword
    ) {
      this.errorMessage =
        'Please fill in all required fields.';
      return;
    }

    // Name Validation

    if (this.name.trim().length > 100) {
      this.errorMessage =
        'Name must not exceed 100 characters.';
      return;
    }

    // Email Validation

    const emailPattern =
      /^[^\s@]+@[^\s@]+\.[^\s@]+$/;

    if (
      !emailPattern.test(this.email.trim()) ||
      this.email.trim().length > 254
    ) {
      this.errorMessage =
        'Please enter a valid email address.';
      return;
    }

    // Password Validation

    if (this.password.length < 8) {
      this.errorMessage =
        'Password must contain at least 8 characters.';
      return;
    }

    if (
      new TextEncoder().encode(this.password).length > 72
    ) {
      this.errorMessage =
        'Password must not exceed 72 bytes.';
      return;
    }

    // Confirm Password Validation

    if (this.password !== this.confirmPassword) {
      this.errorMessage =
        'Passwords do not match.';
      return;
    }

    this.isLoading = true;

    const registerData = {
      name: this.name.trim(),
      email: this.email.trim(),
      password: this.password
    };

    // Backend Registration API

    this.http.post<RegisterResponse>(
      'http://localhost:8080/api/auth/register',
      registerData
    ).subscribe({

      next: (response) => {

        this.isLoading = false;

        this.successMessage =
          response.message ||
          'Registration successful!';

        this.password = '';
        this.confirmPassword = '';

        this.router.navigate(['/login']);
      },

      error: (error) => {

        this.isLoading = false;

        if (error.status === 409) {

          this.errorMessage =
            'This email is already registered.';

        } else if (error.status === 0) {

          this.errorMessage =
            'Unable to connect to the server.';

        } else {

          this.errorMessage =
            error.error?.message ||
            'Registration failed. Please try again.';
        }
      }
    });
  }
}