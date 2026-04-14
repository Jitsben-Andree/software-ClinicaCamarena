import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class PacienteService {
  private URL_API = 'http://localhost:8080/api/pacientes';

  constructor(private http: HttpClient) { }

  registrar(datos: any): Observable<any> {
    return this.http.post(`${this.URL_API}/registrar`, datos);
  }
}