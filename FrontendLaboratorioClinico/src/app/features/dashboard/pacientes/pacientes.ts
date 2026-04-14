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
  private cdr = inject(ChangeDetectorRef); // Herramienta para forzar el repintado en pantalla
  
  pacientes: PacienteResponseDTO[] = [];
  cargando = true;
  errorMensaje = '';

  mostrarModal = false;
  guardando = false;
  pacienteEditandoId: number | null = null; // Guardará el ID si estamos editando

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
    this.cdr.detectChanges(); // Fuerza a pintar el "Cargando..."

    this.pacienteService.obtenerPacientes().subscribe({
      next: (datos) => {
        this.pacientes = datos;
        this.cargando = false;
        this.cdr.detectChanges(); // Fuerza a pintar la tabla con datos
      },
      error: (err) => {
        this.errorMensaje = 'Error al cargar pacientes.';
        this.cargando = false;
        this.cdr.detectChanges();
      }
    });
  }

  // Se ejecuta al darle clic a "Nuevo Paciente" o "Editar"
  abrirModal(paciente?: PacienteResponseDTO) {
    this.mostrarModal = true;
    
    if (paciente) {
      // MODO EDICIÓN: Llenamos el formulario con los datos existentes
      this.pacienteEditandoId = paciente.idPaciente;
      this.pacienteForm.patchValue({
        dni: paciente.dni,
        nombres: paciente.nombres,
        apellidoPaterno: paciente.apellidoPaterno,
        apellidoMaterno: paciente.apellidoMaterno || '',
        fechaNacimiento: paciente.fechaNacimiento,
        sexoBiologico: paciente.sexoBiologico,
        celular: paciente.celular || '',
        correoContacto: paciente.correoContacto,
        password: '' // Se deja vacío intencionalmente
      });
      // Quitamos la obligación de la contraseña porque ya existe su cuenta
      this.pacienteForm.get('password')?.clearValidators();
    } else {
      // MODO NUEVO PACIENTE: Limpiamos todo
      this.pacienteEditandoId = null;
      this.pacienteForm.reset({ sexoBiologico: 'M' });
      // Exigimos contraseña obligatoria para crear la cuenta web
      this.pacienteForm.get('password')?.setValidators([Validators.required, Validators.minLength(6)]);
    }
    
    this.pacienteForm.get('password')?.updateValueAndValidity();
    this.cdr.detectChanges();
  }

  cerrarModal() {
    // Evitamos cerrar el modal si se está guardando para no cortar la petición
    if (!this.guardando) {
      this.mostrarModal = false;
      this.cdr.detectChanges();
    }
  }

  guardarPaciente() {
    // Si falta algún dato obligatorio, no hacemos nada y pintamos en rojo
    if (this.pacienteForm.invalid) {
      this.pacienteForm.markAllAsTouched();
      return;
    }

    this.guardando = true;
    this.cdr.detectChanges();

    const datosFormulario = this.pacienteForm.getRawValue();

    if (this.pacienteEditandoId) {
      // LLAMAMOS AL PUT (ACTUALIZAR)
      this.pacienteService.actualizarPaciente(this.pacienteEditandoId, datosFormulario).subscribe({
        next: () => this.finalizarGuardado('actualizado'),
        error: (err) => this.manejarError(err)
      });
    } else {
      // LLAMAMOS AL POST (CREAR NUEVO)
      this.pacienteService.registrarPaciente(datosFormulario).subscribe({
        next: () => this.finalizarGuardado('registrado'),
        error: (err) => this.manejarError(err)
      });
    }
  }

  // --- Funciones Auxiliares para reciclar código ---
  
  finalizarGuardado(accion: string) {
    console.log(`Paciente ${accion} exitosamente`);
    this.guardando = false;
    this.mostrarModal = false;
    this.cdr.detectChanges();
    this.cargarPacientes(); // Refresca la tabla automáticamente
  }

  manejarError(err: any) {
    console.error('Error al guardar el paciente:', err);
    this.guardando = false;
    this.cdr.detectChanges();
    alert('Error al guardar: ' + (err.error?.message || 'Revisa la consola para más detalles.'));
  }
}