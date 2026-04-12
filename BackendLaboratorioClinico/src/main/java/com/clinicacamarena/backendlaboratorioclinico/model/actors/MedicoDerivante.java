package com.clinicacamarena.backendlaboratorioclinico.model.actors;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "medico_derivante")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MedicoDerivante {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idMedico;

    @Column(length = 20)
    private String cmp;

    @Column(nullable = false, length = 100)
    private String nombres;

    @Column(nullable = false, length = 100)
    private String apellidos;

    @Column(length = 100)
    private String especialidad;
}