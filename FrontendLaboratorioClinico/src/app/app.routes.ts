import { Routes } from '@angular/router';
import { authGuard } from './core/guards/auth-guard';

export const routes: Routes = [
  { path: '', redirectTo: 'login', pathMatch: 'full' },
  { path: 'login', loadComponent: () => import('./features/auth/login/login').then(m => m.Login) },
  
  {
    path: 'dashboard',
    canActivate: [authGuard],
    loadComponent: () => import('./features/dashboard/dashboard').then(m => m.Dashboard),
    children: [
      { path: '', redirectTo: 'resumen', pathMatch: 'full' },
      { path: 'resumen', loadComponent: () => import('./features/dashboard/resumen/resumen').then(m => m.Resumen) },
      { path: 'pacientes', loadComponent: () => import('./features/dashboard/pacientes/pacientes').then(m => m.Pacientes) },
      { path: 'catalogo', loadComponent: () => import('./features/dashboard/catalogo/catalogo').then(m => m.Catalogo) },
      { path: 'ordenes', loadComponent: () => import('./features/dashboard/ordenes/ordenes').then(m => m.Ordenes) },
      { path: 'topico', loadComponent: () => import('./features/dashboard/topico/topico').then(m => m.Topico) }

    ]
  },
  { path: '**', redirectTo: 'login' }
]