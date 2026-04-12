package com.clinicacamarena.backendlaboratorioclinico.model.logistics;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "tipo_muestra")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TipoMuestra {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idTipo;

    @Column(nullable = false, length = 50)
    private String nombre;
}