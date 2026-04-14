import { Injectable, inject } from '@angular/core';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Observable } from 'rxjs';
import { CitaPendienteResponseDTO, MuestraGeneradaResponseDTO } from '../../shared/interfaces/topico.dto';
import { AuthService } from '../service/auth.service';

@Injectable({ providedIn: 'root' })
export class TomaMuestraService {
  private http = inject(HttpClient);
  private authService = inject(AuthService);
  private apiUrl = 'http://localhost:8080/api/toma-muestras';

  private getHeaders(): HttpHeaders {
    return new HttpHeaders().set('Authorization', `Bearer ${this.authService.obtenerToken()}`);
  }

  obtenerPendientes(): Observable<CitaPendienteResponseDTO[]> {
    return this.http.get<CitaPendienteResponseDTO[]>(`${this.apiUrl}/pendientes`, { headers: this.getHeaders() });
  }

  atenderCita(idCita: number): Observable<MuestraGeneradaResponseDTO[]> {
    return this.http.post<MuestraGeneradaResponseDTO[]>(`${this.apiUrl}/atender/${idCita}`, {}, { headers: this.getHeaders() });
  }
}