import { Component, inject } from '@angular/core';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { Router } from '@angular/router';
import { AuthService } from '../../../core/service/auth.service';

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [ReactiveFormsModule], 
  templateUrl: './login.html',
  styleUrl: './login.css' 
})
export class Login {
  // inyección de dependencias 
  private fb = inject(FormBuilder);
  private authService = inject(AuthService);
  private router = inject(Router);

  // definimos las reglas del formulario
  loginForm = this.fb.nonNullable.group({
    correo: ['', [Validators.required, Validators.email]],
    password: ['', [Validators.required]]
  });

  errorMessage = '';

  onSubmit() {
    if (this.loginForm.valid) {
      this.errorMessage = ''; // esot paral limpiarr errores previos
      
      // enviamos la petición a Spring Boot
      this.authService.login(this.loginForm.getRawValue()).subscribe({
        next: (response) => {
          // si es exitoso, guardamos el token
          this.authService.guardarToken(response.token);
          
          //redirigimos al dashboard automáticamente
          this.router.navigate(['/dashboard']);
        },
        error: (err) => {
          // si Spring Boot rechaza la petición (401 o 403)
          this.errorMessage = 'Correo o contraseña incorrectos.';
          console.error(err);
        }
      });
    }
  }
}