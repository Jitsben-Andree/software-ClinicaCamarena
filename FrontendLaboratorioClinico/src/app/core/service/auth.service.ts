import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { LoginRequestDTO, AuthResponseDTO } from '../../shared/interfaces/auth.dto';

@Injectable({
  providedIn: 'root'
})
export class AuthService {
  //inyectamos dependecia de contructor
  private http = inject(HttpClient);

  // la URL base de nuestro endpoint en Spring Boot
  private apiUrl = 'http://localhost:8080/api/auth';

  // aqui enviamos credenciales hacia spring boot
  login(credentials: LoginRequestDTO): Observable<AuthResponseDTO> {
    return this.http.post<AuthResponseDTO>(`${this.apiUrl}/login`, credentials);
  }

  //guarda el token en el navegador del usuario para que no tenga que iniciar sesion cada vez que recarga la pagina.
  guardarToken(token: string): void {
    localStorage.setItem('token_laboratorio', token);
  }

  // recuperamos el token guardado
  obtenerToken(): string | null {
    return localStorage.getItem('token_laboratorio');
  }

  //cioerre de secion borrando el token 
  logout(): void {
    localStorage.removeItem('token_laboratorio');
  }
}