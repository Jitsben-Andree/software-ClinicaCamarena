import { Component } from '@angular/core';
import { RouterOutlet } from '@angular/router';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [RouterOutlet], // ¡VITAL! Importamos la herramienta de rutas
  // El router-outlet es el "hueco" donde Angular inyectará el LoginComponent, DashboardComponent, etc.
  template: `<router-outlet></router-outlet>`, 
  styleUrl: './app.css'
})
export class App {
  title = 'FrontendLaboratorioClinico';
}
