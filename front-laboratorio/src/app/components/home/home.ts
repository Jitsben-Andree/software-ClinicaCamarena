import { Component, OnInit, OnDestroy } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterLink } from '@angular/router';

@Component({
  selector: 'app-home',
  standalone: true,
  imports: [CommonModule, RouterLink],
  templateUrl: './home.html',
  styleUrls: ['./home.css']
})
export class Home implements OnInit, OnDestroy {

  currentSlide = 0;
  currentTestimonial = 0;
  private slideInterval: any;
  private testimonialInterval: any;

  slides = [
    {
      image: 'https://images.unsplash.com/photo-1579154204601-01588f351e67?auto=format&fit=crop&w=2070&q=80',
      title: 'Precisión y Confianza',
      subtitle: 'Tecnología de vanguardia para diagnósticos exactos, cuidando lo que más valoras.'
    },
    {
      image: 'https://images.unsplash.com/photo-1582719478250-c894e4dc240e?auto=format&fit=crop&w=2070&q=80',
      title: 'Tecnología de Punta',
      subtitle: 'Equipos automatizados para garantizar resultados rápidos y 100% seguros.'
    },
    {
      image: 'https://images.unsplash.com/photo-1532938911079-1b06ac7ceec7?auto=format&fit=crop&w=2070&q=80',
      title: 'Expertos a tu Servicio',
      subtitle: 'Un equipo médico altamente capacitado y comprometido con tu bienestar.'
    }
  ];

  testimonials = [
    {
      text: 'Pocas veces he visto un trato tan gentil y absoluto compromiso del personal de una clínica...',
      name: 'Carlos C.',
      avatar: 'https://images.unsplash.com/photo-1507003211169-0a1dd7228f2d?fit=crop&w=200&q=80'
    },
    {
      text: 'Excelente servicio, resultados muy rápidos y el personal siempre dispuesto a resolver mis dudas.',
      name: 'María L.',
      avatar: 'https://images.unsplash.com/photo-1494790108377-be9c29b29330?fit=crop&w=200&q=80'
    }
  ];

  ngOnInit(): void {
    this.startCarousel();
    this.startTestimonialRotation();
  }

  ngOnDestroy(): void {
    if (this.slideInterval) clearInterval(this.slideInterval);
    if (this.testimonialInterval) clearInterval(this.testimonialInterval);
  }

  startCarousel(): void {
    this.slideInterval = setInterval(() => this.nextSlide(), 3000);
  }

  nextSlide(): void {
    this.currentSlide = (this.currentSlide + 1) % this.slides.length;
  }

  prevSlide(): void {
    this.currentSlide = (this.currentSlide - 1 + this.slides.length) % this.slides.length;
  }

  goToSlide(index: number): void {
    this.currentSlide = index;
  }

  startTestimonialRotation(): void {
    this.testimonialInterval = setInterval(() => {
      this.currentTestimonial = (this.currentTestimonial + 1) % this.testimonials.length;
    }, 5000);
  }

  goToTestimonial(index: number): void {
    this.currentTestimonial = index;
  }
}