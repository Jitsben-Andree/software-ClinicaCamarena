package com.clinicacamarena.backendlaboratorioclinico.model.core;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "area_laboratorio")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AreaLaboratorio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idArea;

    @Column(nullable = false, length = 100)
    private String nombre;
}