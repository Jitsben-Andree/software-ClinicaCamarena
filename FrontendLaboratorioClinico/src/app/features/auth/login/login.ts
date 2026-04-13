import { Component, inject } from '@angular/core';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { Router } from '@angular/router';
import { AuthService } from '../../../core/service/auth.service';


@Component({
  selector: 'app-login',
  standalone: true,
  imports: [ReactiveFormsModule], // Importamos la herramienta para formularios
  templateUrl: './login.html',
  styleUrl: './login.css' // Enlaza el archivo de estilos
})
export class Login {
  // Inyección de dependencias moderna
  private fb = inject(FormBuilder);
  private authService = inject(AuthService);
  private router = inject(Router);

  // Definimos las reglas del formulario
  loginForm = this.fb.nonNullable.group({
    correo: ['', [Validators.required, Validators.email]],
    password: ['', [Validators.required]]
  });

  errorMessage = '';

  onSubmit() {
    if (this.loginForm.valid) {
      this.errorMessage = ''; // Limpiamos errores previos
      
      // Enviamos la petición a Spring Boot
      this.authService.login(this.loginForm.getRawValue()).subscribe({
        next: (response) => {
          // Si es exitoso, guardamos el token
          this.authService.guardarToken(response.token);
          alert('¡Login exitoso! Bienvenido ' + response.rol);
          
          // Aquí luego agregaremos: this.router.navigate(['/dashboard']);
        },
        error: (err) => {
          // Si Spring Boot rechaza la petición (401 o 403)
          this.errorMessage = 'Correo o contraseña incorrectos.';
          console.error(err);
        }
      });
    }
  }
}