package com.clinicacamarena.backendlaboratorioclinico.model.core;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;

@Entity
@Table(name = "catalogo_examen")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CatalogoExamen {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idExamen;

    @Column(name = "codigo_interno", nullable = false, unique = true, length = 20)
    private String codigoInterno;

    @Column(name = "nombre_examen", nullable = false, length = 150)
    private String nombreExamen;

    @Column(name = "precio_vigente", nullable = false, precision = 10, scale = 2)
    private BigDecimal precioVigente;

    @Column(name = "tiempo_estimado_horas")
    private Integer tiempoEstimadoHoras;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_area", nullable = false)
    private AreaLaboratorio areaLaboratorio;
}