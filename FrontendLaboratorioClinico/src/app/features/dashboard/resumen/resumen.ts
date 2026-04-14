import { Component, inject, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterLink } from '@angular/router';
import { PacienteService } from '../../../core/services/paciente';
import { ExamenService } from '../../../core/services/examen';
import { TomaMuestraService } from '../../../core/services/toma-muestra';

@Component({
  selector: 'app-resumen',
  standalone: true,
  imports: [CommonModule, RouterLink],
  templateUrl: './resumen.html'
})
export class Resumen implements OnInit {
  
  // Inyectamos los 3 servicios que ya tenemos funcionando
  private pacienteService = inject(PacienteService);
  private examenService = inject(ExamenService);
  private tomaMuestraService = inject(TomaMuestraService);

  fechaHoy = new Date().toLocaleDateString('es-PE', { 
    weekday: 'long', 
    year: 'numeric', 
    month: 'long', 
    day: 'numeric' 
  });

  // Variables para nuestros datos reales (inician en '...' mientras cargan)
  totalPacientes: number | string = '...';
  totalExamenes: number | string = '...';
  muestrasPendientes: number | string = '...';
  
  // Simulado temporalmente porque aún no hay GET de órdenes
  ingresosSimulados: number = 0.00; 

  actividadesRecientes = [
    { id: 1, texto: 'Iniciaste sesión en el sistema', hora: 'Hace un momento', icono: '👋', color: 'bg-blue-100 text-blue-600' },
    { id: 2, texto: 'Conexión con Base de Datos establecida', hora: 'Hoy', icono: '🟢', color: 'bg-green-100 text-green-600' }
  ];

  ngOnInit() {
    this.cargarEstadisticasReales();
  }

  cargarEstadisticasReales() {
    // 1. Contar pacientes reales
    this.pacienteService.obtenerPacientes().subscribe({
      next: (datos) => this.totalPacientes = datos.length,
      error: () => this.totalPacientes = 0
    });

    // 2. Contar exámenes en catálogo reales
    this.examenService.obtenerExamenes().subscribe({
      next: (datos) => this.totalExamenes = datos.length,
      error: () => this.totalExamenes = 0
    });

    // 3. Contar pacientes esperando en el tópico reales
    this.tomaMuestraService.obtenerPendientes().subscribe({
      next: (datos) => this.muestrasPendientes = datos.length,
      error: () => this.muestrasPendientes = 0
    });
  }
}