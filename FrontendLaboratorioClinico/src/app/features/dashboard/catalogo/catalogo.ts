import { Component, inject, OnInit, ChangeDetectorRef } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms'; // <-- Importar ReactiveFormsModule
import { ExamenService } from '../../../core/services/examen';
import { ExamenResponseDTO } from '../../../shared/interfaces/examen.dto';

@Component({
  selector: 'app-catalogo',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule], // <-- Agregarlo aquí
  templateUrl: './catalogo.html'
})
export class Catalogo implements OnInit {
  
  private examenService = inject(ExamenService);
  private fb = inject(FormBuilder);
  private cdr = inject(ChangeDetectorRef);
  
  examenes: ExamenResponseDTO[] = [];
  cargando = true;
  errorMensaje = '';

  // Variables del Modal
  mostrarModal = false;
  guardando = false;

  // Formulario Reactivo
  examenForm = this.fb.nonNullable.group({
    codigoInterno: ['', Validators.required],
    nombreExamen: ['', Validators.required],
    precioVigente: [0, [Validators.required, Validators.min(0)]],
    tiempoEstimadoHoras: [1],
    idArea: [1, Validators.required] // Por defecto ID 1 (Hematología)
  });

  ngOnInit() {
    this.cargarExamenes();
  }

  cargarExamenes() {
    this.cargando = true;
    this.cdr.detectChanges();

    this.examenService.obtenerExamenes().subscribe({
      next: (datos) => {
        this.examenes = datos;
        this.cargando = false;
        this.cdr.detectChanges();
      },
      error: (err) => {
        this.errorMensaje = 'Error al cargar el catálogo de exámenes.';
        this.cargando = false;
        this.cdr.detectChanges();
      }
    });
  }

  // Métodos del Modal
  abrirModal() {
    this.examenForm.reset({ idArea: 1, precioVigente: 0, tiempoEstimadoHoras: 1 });
    this.mostrarModal = true;
    this.cdr.detectChanges();
  }

  cerrarModal() {
    if (!this.guardando) {
      this.mostrarModal = false;
      this.cdr.detectChanges();
    }
  }

  guardarExamen() {
    if (this.examenForm.invalid) {
      this.examenForm.markAllAsTouched();
      return;
    }

    this.guardando = true;
    this.cdr.detectChanges();

    this.examenService.registrarExamen(this.examenForm.getRawValue()).subscribe({
      next: () => {
        this.guardando = false;
        this.mostrarModal = false;
        this.cdr.detectChanges();
        this.cargarExamenes();
      },
      error: (err) => {
        console.error('Error al guardar el examen:', err);
        this.guardando = false;
        this.cdr.detectChanges();
        alert('Error: ' + (err.error?.message || 'Revisa la consola.'));
      }
    });
  }
}
