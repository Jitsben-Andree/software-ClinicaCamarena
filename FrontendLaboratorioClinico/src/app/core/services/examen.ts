import { Injectable, inject } from '@angular/core';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Observable } from 'rxjs';
import { ExamenResponseDTO } from '../../shared/interfaces/examen.dto';
import { AuthService } from '../service/auth.service';

@Injectable({
  providedIn: 'root'
})
export class ExamenService {
  private http = inject(HttpClient);
  private authService = inject(AuthService);
  private apiUrl = 'http://localhost:8080/api/examenes';

  obtenerExamenes(): Observable<ExamenResponseDTO[]> {
    const token = this.authService.obtenerToken();
    const headers = new HttpHeaders().set('Authorization', `Bearer ${token}`);
    
    return this.http.get<ExamenResponseDTO[]>(`${this.apiUrl}/lista`, { headers });
  }
  registrarExamen(examen: any): Observable<ExamenResponseDTO> {
  const headers = new HttpHeaders().set('Authorization', `Bearer ${this.authService.obtenerToken()}`);
  return this.http.post<ExamenResponseDTO>(`${this.apiUrl}/registrar`, examen, { headers });
}

}