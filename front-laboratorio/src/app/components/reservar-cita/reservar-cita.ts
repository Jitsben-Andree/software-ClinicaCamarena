import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-reservar-cita',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './reservar-cita.html',
  styleUrl: './reservar-cita.css'
})
export class ReservarCita {
  servicioSeleccionado: string = 'analisis';
  
  // VARIABLE NUEVA
  mostrarMensaje: boolean = false;

  seleccionar(id: string) {
    this.servicioSeleccionado = id;
  }

  // FUNCIÓN NUEVA
  confirmarReserva(event: Event) {
    event.preventDefault(); // Evita que la página se recargue
    this.mostrarMensaje = true;
    
    // Ocultar después de 4 segundos
    setTimeout(() => {
      this.mostrarMensaje = false;
    }, 4000);
  }
}