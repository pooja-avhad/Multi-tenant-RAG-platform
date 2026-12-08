import { inject } from '@angular/core';
import { CanActivateFn, Router } from '@angular/router';

export const adminGuard: CanActivateFn = () => {

  const router = inject(Router);

  const token = sessionStorage.getItem('token');
  const role = sessionStorage.getItem('role');

  if (!token) {
    return router.createUrlTree(['/login']);
  }

  if (role !== 'ADMIN') {
    return router.createUrlTree(['/dashboard']);
  }

  return true;
};