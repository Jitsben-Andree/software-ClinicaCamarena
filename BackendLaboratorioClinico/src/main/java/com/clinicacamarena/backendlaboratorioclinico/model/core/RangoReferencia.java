package com.clinicacamarena.backendlaboratorioclinico.model.core;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;

@Entity
@Table(name = "rango_referencia")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RangoReferencia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idRango;

    @Column(name = "sexo_aplica", nullable = false, length = 1)
    private String sexoAplica;

    @Column(name = "edad_min_dias")
    private Integer edadMinDias;

    @Column(name = "edad_max_dias")
    private Integer edadMaxDias;

    @Column(name = "valor_minimo", precision = 10, scale = 4)
    private BigDecimal valorMinimo;

    @Column(name = "valor_maximo", precision = 10, scale = 4)
    private BigDecimal valorMaximo;

    @Column(name = "texto_referencia", length = 255)
    private String textoReferencia;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_parametro", nullable = false)
    private Parametro parametro;
}