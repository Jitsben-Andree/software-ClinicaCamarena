import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-resultados',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './resultados.html',
  styleUrls: ['./resultados.css']
})
export class ResultadosComponent {
  isLoggedIn = false;
  activeTab: 'login' | 'register' = 'login'; // Controla qué formulario se ve

  paciente = { nombre: 'Sebastián Meza', id: '74859612' };
  examenes = [
    { fecha: '12/04/2026', nombre: 'Hemograma Completo', estado: 'Listo', link: '#' },
    { fecha: '10/04/2026', nombre: 'Perfil Lipídico', estado: 'Listo', link: '#' }
  ];

  setTab(tab: 'login' | 'register') {
    this.activeTab = tab;
  }

  login() { this.isLoggedIn = true; }
  logout() { this.isLoggedIn = false; }
}