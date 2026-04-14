import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterLink } from '@angular/router';

@Component({
  selector: 'app-plan-salud',
  standalone: true,
  imports: [CommonModule, RouterLink],
  templateUrl: './plan-salud.html',
  styleUrls: ['./plan-salud.css']
})
export class PlanSaludComponent {
  planes = [
    {
      nombre: 'Plan Básico',
      precio: '29',
      color: '#00965e',
      beneficios: ['Hemograma trimestral', 'Consulta nutricional', '15% desc. en farmacias', 'Atención preferente']
    },
    {
      nombre: 'Plan Familiar',
      precio: '89',
      color: '#00b89c',
      popular: true,
      beneficios: ['Hasta 4 integrantes', 'Chequeo anual completo', '25% desc. en especialistas', 'Ambulancia 24/7']
    },
    {
      nombre: 'Plan Senior',
      precio: '59',
      color: '#1e293b',
      beneficios: ['Perfil geriátrico mensual', 'Atención a domicilio', 'Monitoreo de glucosa', 'Telemedicina ilimitada']
    }
  ];
}