import { Injectable, inject } from '@angular/core';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Observable } from 'rxjs';
import { OrdenAtencionRequestDTO, OrdenAtencionResponseDTO } from '../../shared/interfaces/orden.dto';
import { AuthService } from '../service/auth.service';

@Injectable({
  providedIn: 'root'
})
export class OrdenService {
  private http = inject(HttpClient);
  private authService = inject(AuthService);
  private apiUrl = 'http://localhost:8080/api/ordenes';

  // Función reutilizable para inyectar el token de seguridad
  private getHeaders(): HttpHeaders {
    return new HttpHeaders().set('Authorization', `Bearer ${this.authService.obtenerToken()}`);
  }

  // Método para enviar el carrito de compras a Spring Boot
  crearOrden(orden: OrdenAtencionRequestDTO): Observable<OrdenAtencionResponseDTO> {
    return this.http.post<OrdenAtencionResponseDTO>(`${this.apiUrl}/crear`, orden, { headers: this.getHeaders() });
  }
}
