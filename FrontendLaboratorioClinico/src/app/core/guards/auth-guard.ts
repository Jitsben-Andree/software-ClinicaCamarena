import { inject } from '@angular/core';
import { CanActivateFn, Router } from '@angular/router';
import { AuthService } from '../service/auth.service';

export const authGuard: CanActivateFn = (route, state) => {
  const authService = inject(AuthService);
  const router = inject(Router);

  // si nustro usuario tiene un token guardado, lo dejamos pasar osea un return true
  if (authService.obtenerToken()) {
    return true;
  }

  // si no tiene token, lo pateamos a la pantalla de login y bloqueamos el paso return false
  router.navigate(['/login']);
  return false;
};