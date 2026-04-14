import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterLink, Router } from '@angular/router';
import { FormsModule } from '@angular/forms';
import { PacienteService } from '../../services/paciente'; 

@Component({
  selector: 'app-register',
  standalone: true,
  imports: [CommonModule, RouterLink, FormsModule],
  templateUrl: './register.html',
  styleUrl: './register.css'
})
export class Register {

  nuevoPaciente = {
    dni: '',
    nombres: '',
    apellidoPaterno: '',
    apellidoMaterno: '',
    fechaNacimiento: '', 
    sexoBiologico: '',   
    celular: '',
    correoContacto: '',
    password: ''
  };

  constructor(
    private pacienteService: PacienteService,
    private router: Router
  ) {}

  onRegister() {
    // 1. Validar que la fecha no esté vacía para evitar errores de conversión
    if (!this.nuevoPaciente.fechaNacimiento) {
      alert('Por favor, selecciona una fecha de nacimiento válida.');
      return;
    }

    // 2. Limpieza de Sexo Biológico (Aseguramos que sea solo 'M' o 'F')
    let sexoFinal = this.nuevoPaciente.sexoBiologico;
    if (sexoFinal === 'Masculino' || sexoFinal === 'M') sexoFinal = 'M';
    else if (sexoFinal === 'Femenino' || sexoFinal === 'F') sexoFinal = 'F';

    // 3. Formateo de Fecha (Aseguramos YYYY-MM-DD para Spring Boot)
    // El input date a veces puede venir con horas, lo cortamos
    const fechaLimpia = this.nuevoPaciente.fechaNacimiento.split('T')[0];

    // 4. Creamos la copia limpia con los campos exactos del DTO
    const datosParaEnviar = {
      ...this.nuevoPaciente,
      sexoBiologico: sexoFinal,
      fechaNacimiento: fechaLimpia
    };

    console.log('Enviando datos finales al Backend:', datosParaEnviar);

    this.pacienteService.registrar(datosParaEnviar).subscribe({
      next: (res) => {
        console.log('Respuesta Exitosa:', res);
        alert('¡POR FIN! Registro exitoso. Ya puedes iniciar sesión.');
        this.router.navigate(['/login']);
      },
      error: (err) => {
        console.error('Error detallado del Backend:', err);
        
        // Extraemos el mensaje de error que configuramos en el Controller
        const errorMsg = err.error || 'Error desconocido';
        
        if (err.status === 409) {
          alert('Error: El DNI o Correo ya existen.');
        } else if (err.status === 400) {
          // Si el backend envió un mensaje específico (como el del Try/Catch) lo mostramos
          alert('Servidor dice: ' + errorMsg);
        } else {
          alert('Ups! Error ' + err.status + ': ' + errorMsg);
        }
      }
    });
  }
}