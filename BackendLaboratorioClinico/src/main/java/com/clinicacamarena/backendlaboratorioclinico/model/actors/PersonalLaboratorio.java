package com.clinicacamarena.backendlaboratorioclinico.model.actors;

import com.clinicacamarena.backendlaboratorioclinico.model.security.Usuario;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "personal_laboratorio")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PersonalLaboratorio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idPersonal;

    @Column(nullable = false, unique = true, length = 15)
    private String dni;

    @Column(nullable = false, length = 100)
    private String nombres;

    @Column(nullable = false, length = 100)
    private String apellidos;

    @Column(name = "codigo_colegiatura", length = 50)
    private String codigoColegiatura;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_usuario", unique = true, nullable = false)
    private Usuario usuario;
}