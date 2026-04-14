import { Component, OnInit, OnDestroy } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterLink, Router } from '@angular/router'; 
import { FormsModule } from '@angular/forms'; 
import { AuthService, LoginRequest } from '../../services/auth';

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [CommonModule, RouterLink, FormsModule], 
  templateUrl: './login.html',
  styleUrls: ['./login.css']
})
export class Login implements OnInit, OnDestroy {

  loginData: LoginRequest = {
    correo: '',
    password: ''
  };

  // Intervalos para el diseño visual
  private slideInterval: any;
  private testimonialInterval: any;

  constructor(
    private authService: AuthService,
    private router: Router
  ) {}

  ngOnInit(): void {
    this.startCarousel();
  }

  ngOnDestroy(): void {
    if (this.slideInterval) clearInterval(this.slideInterval);
    if (this.testimonialInterval) clearInterval(this.testimonialInterval);
  }

  onLogin(): void {
    // Validación básica antes de llamar al servidor
    if (!this.loginData.correo || !this.loginData.password) {
      alert('Por favor, ingresa tu correo y contraseña.');
      return;
    }

    console.log('Enviando credenciales...', this.loginData.correo);
    
    this.authService.login(this.loginData).subscribe({
      next: (res) => {
        console.log('¡Login exitoso!', res);
        
        // --- PERSISTENCIA DE SESIÓN ---
        // Guardamos los datos que devuelve tu AuthResponseDTO
        if (res.token) {
          localStorage.setItem('token', res.token);
          localStorage.setItem('user_id', res.idUsuario.toString());
          localStorage.setItem('user_email', res.correo);
          localStorage.setItem('user_role', res.rol);

          alert('Bienvenido de nuevo, ' + res.correo);
          this.router.navigate(['/home']); 
        }
      },
      error: (err) => {
        console.error('Error en login:', err);
        
        // Manejo de errores específicos del backend
        if (err.status === 403 || err.status === 401) {
          alert('Correo o contraseña incorrectos. Revisa tus datos.');
        } else {
          alert('Error de conexión con el servidor. Verifica que el Backend esté corriendo.');
        }
      }
    });
  }

  // Lógica simple para efectos visuales (puedes expandir tus arrays de slides si gustas)
  startCarousel(): void {
    this.slideInterval = setInterval(() => {
      // Aquí podrías rotar imágenes si añades más al array de slides
    }, 5000);
  }
}