import { Routes } from '@angular/router';
import { Home } from './components/home/home';

// Importaciones de tus componentes
import { Nosotros } from './components/nosotros/nosotros';
import { Servicios } from './components/servicios/servicios';
import { PlanSaludComponent } from './components/plan-salud/plan-salud';
import { ResultadosComponent } from './components/resultados/resultados';
import { ReservarCita } from './components/reservar-cita/reservar-cita';
// Agregamos tus componentes de Login y Register
import { Login } from './components/login/login';
import { Register } from './components/register/register';

export const routes: Routes = [
  { path: '', component: Home }, 
  { path: 'nosotros', component: Nosotros },
  { path: 'servicios', component: Servicios },
  { path: 'plan-salud', component: PlanSaludComponent },
  { path: 'resultados', component: ResultadosComponent },
  { path: 'reservar-cita', component: ReservarCita },
  // Estas son las rutas que faltaban para tus componentes independientes
  { path: 'login', component: Login },
  { path: 'registro', component: Register },
  
  // Ruta comodín para redireccionar al inicio si la URL no existe
  { path: '**', redirectTo: '', pathMatch: 'full' } 
];