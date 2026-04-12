package com.clinicacamarena.backendlaboratorioclinico.model.core;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "parametro")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Parametro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idParametro;

    @Column(name = "nombre_parametro", nullable = false, length = 150)
    private String nombreParametro;

    @Column(name = "unidad_medida", length = 30)
    private String unidadMedida;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_examen", nullable = false)
    private CatalogoExamen catalogoExamen;
}