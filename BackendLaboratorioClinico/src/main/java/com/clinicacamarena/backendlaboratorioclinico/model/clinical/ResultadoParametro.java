package com.clinicacamarena.backendlaboratorioclinico.model.clinical;

import com.clinicacamarena.backendlaboratorioclinico.model.actors.PersonalLaboratorio;
import com.clinicacamarena.backendlaboratorioclinico.model.core.Parametro;
import com.clinicacamarena.backendlaboratorioclinico.model.logistics.MuestraFisica;
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "resultado_parametro")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ResultadoParametro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idResultado;

    @Column(name = "valor_obtenido", precision = 10, scale = 4)
    private BigDecimal valorObtenido;

    @Column(name = "observacion_tecnica", length = 255)
    private String observacionTecnica;

    @Column(name = "fecha_validacion")
    private LocalDateTime fechaValidacion;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_muestra", nullable = false)
    private MuestraFisica muestraFisica;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_parametro", nullable = false)
    private Parametro parametro;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_personal_validador")
    private PersonalLaboratorio personalValidador;
}