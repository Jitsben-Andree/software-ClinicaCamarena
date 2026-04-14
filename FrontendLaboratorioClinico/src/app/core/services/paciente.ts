import { Injectable, inject } from '@angular/core';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Observable } from 'rxjs';
import { PacienteRegistroRequestDTO, PacienteResponseDTO } from '../../shared/interfaces/paciente.dto';
import { AuthService } from '../service/auth.service';
import { ExamenResponseDTO } from '../../shared/interfaces/examen.dto';

@Injectable({
  providedIn: 'root'
})
export class PacienteService {
  private http = inject(HttpClient);
  private authService = inject(AuthService);
  private apiUrl = 'http://localhost:8080/api/pacientes';

  // Función reutilizable para el token
  private getHeaders(): HttpHeaders {
    const token = this.authService.obtenerToken();
    return new HttpHeaders().set('Authorization', `Bearer ${token}`);
  }

  obtenerPacientes(): Observable<PacienteResponseDTO[]> {
    return this.http.get<PacienteResponseDTO[]>(`${this.apiUrl}/lista`, { headers: this.getHeaders() });
  }

  // NUEVO: Método para enviar los datos al backend
  registrarPaciente(paciente: PacienteRegistroRequestDTO): Observable<PacienteResponseDTO> {
    return this.http.post<PacienteResponseDTO>(`${this.apiUrl}/registrar`, paciente, { headers: this.getHeaders() });
  }
  
  actualizarPaciente(id: number, paciente: any): Observable<PacienteResponseDTO> {
  return this.http.put<PacienteResponseDTO>(`${this.apiUrl}/${id}`, paciente, { headers: this.getHeaders() });
  }

  
}