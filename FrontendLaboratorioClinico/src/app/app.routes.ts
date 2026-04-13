import { Routes } from '@angular/router';

export const routes: Routes = [
  //ruta por defecto, si alguien entra a "localhost:4200/" lo enviamos directo al login
  {
    path: '',
    redirectTo: 'login',
    pathMatch: 'full'
  },
  
  //esta ruta de login, usamos "Lazy Loading" para que la app cargue rapidísimo
  {
    path: 'login',
    loadComponent: () => import('./features/auth/login/login').then(m => m.Login)
  },

  // ruta de Respaldo (Wildcard): Si alguien escribe una URL que no existe (ej. localhost:4200/asdfg),
  // lo regresamos a la pantalla de login por seguridad.
  {
    path: '**',
    redirectTo: 'login'
  }
];