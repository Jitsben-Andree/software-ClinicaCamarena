import { Component, inject, OnInit, ChangeDetectorRef } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { PacienteService } from '../../../core/services/paciente';
import { PacienteResponseDTO } from '../../../shared/interfaces/paciente.dto';

@Component({
  selector: 'app-pacientes',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule],
  templateUrl: './pacientes.html'
})
export class Pacientes implements OnInit {
  
  private pacienteService = inject(PacienteService);
  private fb = inject(FormBuilder);
  private cdr = inject(ChangeDetectorRef);
  
  pacientes: PacienteResponseDTO[] = [];
  cargando = true;
  errorMensaje = '';

  mostrarModal = false;
  guardando = false;
  pacienteEditandoId: number | null = null;
  mensajeErrorModal = ''; // NUEVA VARIABLE: Para mostrar el error en el cuadro rojo

  // Definición del formulario reactivo
  pacienteForm = this.fb.nonNullable.group({
    dni: ['', [Validators.required, Validators.minLength(8), Validators.maxLength(15)]],
    nombres: ['', Validators.required],
    apellidoPaterno: ['', Validators.required],
    apellidoMaterno: [''],
    fechaNacimiento: ['', Validators.required],
    sexoBiologico: ['M', Validators.required],
    celular: [''],
    correoContacto: ['', [Validators.required, Validators.email]],
    password: ['', [Validators.required, Validators.minLength(6)]]
  });

  ngOnInit() {
    this.cargarPacientes();
  }

  cargarPacientes() {
    this.cargando = true;
    this.cdr.detectChanges();

    this.pacienteService.obtenerPacientes().subscribe({
      next: (datos) => {
        this.pacientes = datos;
        this.cargando = false;
        this.cdr.detectChanges();
      },
      error: (err) => {
        this.errorMensaje = 'Error al cargar pacientes.';
        this.cargando = false;
        this.cdr.detectChanges();
      }
    });
  }

  abrirModal(paciente?: PacienteResponseDTO) {
    this.mostrarModal = true;
    this.mensajeErrorModal = ''; // Limpiamos cualquier error previo
    this.guardando = false; // Nos aseguramos de que el botón no esté colgado
    
    if (paciente) {
      this.pacienteEditandoId = paciente.idPaciente;
      this.pacienteForm.patchValue({
        dni: paciente.dni,
        nombres: paciente.nombres || '',
        apellidoPaterno: paciente.apellidoPaterno || '',
        apellidoMaterno: paciente.apellidoMaterno || '',
        fechaNacimiento: paciente.fechaNacimiento,
        sexoBiologico: paciente.sexoBiologico || 'M',
        celular: paciente.celular || '',
        correoContacto: paciente.correoContacto,
        password: '' 
      });
      this.pacienteForm.get('password')?.clearValidators();
    } else {
      this.pacienteEditandoId = null;
      this.pacienteForm.reset({ sexoBiologico: 'M' });
      this.pacienteForm.get('password')?.setValidators([Validators.required, Validators.minLength(6)]);
    }
    
    this.pacienteForm.get('password')?.updateValueAndValidity();
    this.cdr.detectChanges();
  }

  cerrarModal() {
    if (!this.guardando) {
      this.mostrarModal = false;
      this.mensajeErrorModal = '';
      this.cdr.detectChanges();
    }
  }

  guardarPaciente() {
    if (this.pacienteForm.invalid) {
      this.pacienteForm.markAllAsTouched();
      return;
    }

    this.guardando = true;
    this.mensajeErrorModal = ''; // Ocultamos el error al intentar de nuevo
    this.cdr.detectChanges();

    const datosFormulario = this.pacienteForm.getRawValue();

    if (this.pacienteEditandoId) {
      this.pacienteService.actualizarPaciente(this.pacienteEditandoId, datosFormulario).subscribe({
        next: () => this.finalizarGuardado('actualizado'),
        error: (err) => this.manejarError(err)
      });
    } else {
      this.pacienteService.registrarPaciente(datosFormulario).subscribe({
        next: () => this.finalizarGuardado('registrado'),
        error: (err) => this.manejarError(err)
      });
    }
  }
  
  finalizarGuardado(accion: string) {
    console.log(`Paciente ${accion} exitosamente`);
    this.guardando = false;
    this.mostrarModal = false;
    this.cdr.detectChanges();
    this.cargarPacientes(); 
  }

  manejarError(err: any) {
    console.error('Error del servidor:', err);
    this.guardando = false; // ¡AQUÍ ESTÁ LA MAGIA! Detiene el círculo de carga
    
    // Mostramos un mensaje claro en la pantalla
    const mensajeBackend = err.error?.message || err.error;
    if (typeof mensajeBackend === 'string' && mensajeBackend.includes('Error')) {
        this.mensajeErrorModal = mensajeBackend;
    } else {
        this.mensajeErrorModal = 'Ocurrió un error. Verifica que el DNI o Correo no estén registrados en otro paciente.';
    }
    this.cdr.detectChanges();
  }
}