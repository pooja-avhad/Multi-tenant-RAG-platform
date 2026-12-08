import { inject } from '@angular/core';
import {
  CanActivateFn,
  Router
} from '@angular/router';

export const authGuard: CanActivateFn = () => {

  const router = inject(Router);

  const token = sessionStorage.getItem('token');

  // Check if token exists

  if (token) {

    try {

      const parts = token.split('.');

      if (parts.length !== 3) {
        throw new Error('Invalid token');
      }

      const payload = JSON.parse(
        atob(
          parts[1]
            .replace(/-/g, '+')
            .replace(/_/g, '/')
        )
      );

      // Check token expiration

      const currentTime = Math.floor(
        Date.now() / 1000
      );

      if (
        typeof payload.exp === 'number' &&
        payload.exp > currentTime
      ) {
        return true;
      }

    } catch {
      console.warn('Invalid authentication token');
    }
  }

  // Remove expired or invalid session

  sessionStorage.removeItem('token');
  sessionStorage.removeItem('name');
  sessionStorage.removeItem('email');
  sessionStorage.removeItem('role');

  // Redirect to Login Page

  return router.createUrlTree(['/login']);
};
