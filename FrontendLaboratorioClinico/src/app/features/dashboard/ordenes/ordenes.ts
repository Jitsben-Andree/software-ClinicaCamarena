import { Component, inject, OnInit, ChangeDetectorRef } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { OrdenService } from '../../../core/services/orden';
import { PacienteService } from '../../../core/services/paciente';
import { ExamenService } from '../../../core/services/examen';
import { PacienteResponseDTO } from '../../../shared/interfaces/paciente.dto';
import { ExamenResponseDTO } from '../../../shared/interfaces/examen.dto';
import { OrdenAtencionRequestDTO } from '../../../shared/interfaces/orden.dto';

@Component({
  selector: 'app-ordenes',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './ordenes.html'
})
export class Ordenes implements OnInit {
  
  private ordenService = inject(OrdenService);
  private pacienteService = inject(PacienteService);
  private examenService = inject(ExamenService);
  private cdr = inject(ChangeDetectorRef);

  pacientesDisponibles: PacienteResponseDTO[] = [];
  examenesDisponibles: ExamenResponseDTO[] = [];

  pacienteSeleccionado: PacienteResponseDTO | null = null;
  carritoExamenes: ExamenResponseDTO[] = [];
  
  // --- NUEVAS VARIABLES PARA CITA Y PAGO ---
  tipoAtencion: 'INMEDIATA' | 'PROGRAMADA' = 'INMEDIATA';
  fechaCita: string = '';
  horaCita: string = '';
  metodoPago: string = 'EFECTIVO';
  // -----------------------------------------

  cargandoDatos = true;
  guardandoOrden = false;
  ordenGeneradaExitosamente = false;
  codigoOrdenGenerada = '';

  busquedaPaciente = '';
  busquedaExamen = '';

  ngOnInit() {
    this.cargarDatosIniciales();
  }

  cargarDatosIniciales() {
    this.cargandoDatos = true;
    this.pacienteService.obtenerPacientes().subscribe({
      next: (pacientes) => {
        this.pacientesDisponibles = pacientes;
        this.examenService.obtenerExamenes().subscribe({
          next: (examenes) => {
            this.examenesDisponibles = examenes;
            this.cargandoDatos = false;
            this.cdr.detectChanges();
          },
          error: (err) => { console.error('Error', err); this.cargandoDatos = false; }
        });
      },
      error: (err) => { console.error('Error', err); this.cargandoDatos = false; }
    });
  }

  seleccionarPaciente(paciente: PacienteResponseDTO) {
    this.pacienteSeleccionado = paciente;
    this.busquedaPaciente = '';
    this.cdr.detectChanges();
  }

  agregarAlCarrito(examen: ExamenResponseDTO) {
    if (!this.carritoExamenes.some(e => e.idExamen === examen.idExamen)) {
      this.carritoExamenes.push(examen);
      this.busquedaExamen = '';
      this.cdr.detectChanges();
    }
  }

  quitarDelCarrito(index: number) {
    this.carritoExamenes.splice(index, 1);
    this.cdr.detectChanges();
  }

  calcularTotal(): number {
    return this.carritoExamenes.reduce((total, examen) => total + examen.precioVigente, 0);
  }

  get pacientesFiltrados() {
    if (!this.busquedaPaciente) return [];
    return this.pacientesDisponibles.filter(p => 
      p.dni.includes(this.busquedaPaciente) || p.nombreCompleto.toLowerCase().includes(this.busquedaPaciente.toLowerCase())
    ).slice(0, 5);
  }

  get examenesFiltrados() {
    if (!this.busquedaExamen) return [];
    return this.examenesDisponibles.filter(e => 
      e.codigoInterno.includes(this.busquedaExamen.toUpperCase()) || e.nombreExamen.toLowerCase().includes(this.busquedaExamen.toLowerCase())
    ).slice(0, 5);
  }

  generarOrden() {
    // Validaciones extra para la cita programada
    if (this.tipoAtencion === 'PROGRAMADA' && (!this.fechaCita || !this.horaCita)) {
      alert('Por favor, selecciona la fecha y hora de la cita programada.');
      return;
    }

    this.guardandoOrden = true;
    this.cdr.detectChanges();

    const nuevaOrden: OrdenAtencionRequestDTO = {
      idPaciente: this.pacienteSeleccionado!.idPaciente,
      tipoAtencion: this.tipoAtencion,
      fechaCita: this.tipoAtencion === 'PROGRAMADA' ? this.fechaCita : null,
      horaCita: this.tipoAtencion === 'PROGRAMADA' ? this.horaCita + ':00' : null, // Backend espera HH:mm:ss
      metodoPago: this.metodoPago,
      detalles: this.carritoExamenes.map(examen => ({
        idExamen: examen.idExamen,
        precioHistorico: examen.precioVigente
      }))
    };

    this.ordenService.crearOrden(nuevaOrden).subscribe({
      next: (response) => {
        this.guardandoOrden = false;
        this.ordenGeneradaExitosamente = true;
        this.codigoOrdenGenerada = response.codigoOrden;
        this.cdr.detectChanges();
      },
      error: (err) => {
        console.error('Error al generar:', err);
        this.guardandoOrden = false;
        alert('Error al guardar la orden.');
        this.cdr.detectChanges();
      }
    });
  }

  reiniciarVenta() {
    this.pacienteSeleccionado = null;
    this.carritoExamenes = [];
    this.tipoAtencion = 'INMEDIATA';
    this.fechaCita = '';
    this.horaCita = '';
    this.metodoPago = 'EFECTIVO';
    this.ordenGeneradaExitosamente = false;
    this.codigoOrdenGenerada = '';
    this.cdr.detectChanges();
  }
}
