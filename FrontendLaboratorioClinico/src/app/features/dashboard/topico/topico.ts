import { Component, inject, OnInit, ChangeDetectorRef } from '@angular/core';
import { CommonModule } from '@angular/common';
import { TomaMuestraService } from '../../../core/services/toma-muestra';
import { CitaPendienteResponseDTO, MuestraGeneradaResponseDTO } from '../../../shared/interfaces/topico.dto';

@Component({
  selector: 'app-topico',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './topico.html'
})
export class Topico implements OnInit {
  private tomaMuestraService = inject(TomaMuestraService);
  private cdr = inject(ChangeDetectorRef);

  pacientesEnEspera: CitaPendienteResponseDTO[] = [];
  cargando = true;
  procesandoId: number | null = null; // Para saber qué botón está girando

  // Variables para el Modal de Códigos de Barras
  mostrarModalEtiquetas = false;
  etiquetasGeneradas: MuestraGeneradaResponseDTO[] = [];
  pacienteAtendido: string = '';

  ngOnInit() {
    this.cargarPendientes();
  }

  cargarPendientes() {
    this.cargando = true;
    this.tomaMuestraService.obtenerPendientes().subscribe({
      next: (datos) => {
        this.pacientesEnEspera = datos;
        this.cargando = false;
        this.cdr.detectChanges();
      },
      error: (err) => {
        console.error('Error cargando lista de espera', err);
        this.cargando = false;
        this.cdr.detectChanges();
      }
    });
  }

  atenderPaciente(cita: CitaPendienteResponseDTO) {
    // Confirmación de seguridad
    if (!confirm(`¿Estás seguro de llamar y atender a ${cita.nombrePaciente}?`)) return;

    this.procesandoId = cita.idCita;
    this.pacienteAtendido = cita.nombrePaciente;
    this.cdr.detectChanges();

    this.tomaMuestraService.atenderCita(cita.idCita).subscribe({
      next: (etiquetas) => {
        this.procesandoId = null;
        this.etiquetasGeneradas = etiquetas;
        this.mostrarModalEtiquetas = true; 
        this.cargarPendientes(); 
        this.cdr.detectChanges();
      },
      error: (err) => {
        console.error('Error al atender', err);
        alert('Hubo un error al generar las etiquetas.');
        this.procesandoId = null;
        this.cdr.detectChanges();
      }
    });
  }

  cerrarModalEtiquetas() {
    this.mostrarModalEtiquetas = false;
    this.etiquetasGeneradas = [];
    this.cdr.detectChanges();
  }
}