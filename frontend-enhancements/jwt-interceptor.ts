import { inject } from '@angular/core';
import {
  HttpInterceptorFn,
  HttpErrorResponse
} from '@angular/common/http';

import { Router } from '@angular/router';
import { catchError, throwError } from 'rxjs';

export const jwtInterceptor: HttpInterceptorFn = (
  req,
  next
) => {

  const router = inject(Router);

  const token = sessionStorage.getItem('token');

  const apiUrl = 'http://localhost:8080/api/';

  // Only intercept our Backend API requests

  const isBackendRequest =
    req.url.startsWith(apiUrl);

  const isAuthRequest =
    req.url.startsWith(apiUrl + 'auth/');

  if (!isBackendRequest || isAuthRequest) {
    return next(req);
  }

  // Add JWT Token to protected API requests

  let authReq = req;

  if (token) {

    authReq = req.clone({
      setHeaders: {
        Authorization: `Bearer ${token}`
      }
    });

  }

  // Handle Unauthorized Requests

  return next(authReq).pipe(

    catchError((error: HttpErrorResponse) => {

      if (error.status === 401) {

        sessionStorage.removeItem('token');
        sessionStorage.removeItem('name');
        sessionStorage.removeItem('email');
        sessionStorage.removeItem('role');

        router.navigate(['/login']);

      }

      return throwError(() => error);

    })

  );
};