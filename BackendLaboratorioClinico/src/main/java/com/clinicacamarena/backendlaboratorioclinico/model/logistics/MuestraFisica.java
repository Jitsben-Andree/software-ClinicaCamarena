package com.clinicacamarena.backendlaboratorioclinico.model.logistics;

import com.clinicacamarena.backendlaboratorioclinico.model.actors.PersonalLaboratorio;
import com.clinicacamarena.backendlaboratorioclinico.model.transactional.DetalleOrden;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "muestra_fisica")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MuestraFisica {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idMuestra;

    @Column(name = "codigo_barras", nullable = false, unique = true, length = 100)
    private String codigoBarras;

    @Column(name = "fecha_hora_extraccion", nullable = false)
    private LocalDateTime fechaHoraExtraccion;

    @Column(name = "estado_muestra", nullable = false, length = 30)
    private String estadoMuestra;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_tipo", nullable = false)
    private TipoMuestra tipoMuestra;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_detalle_orden", nullable = false)
    private DetalleOrden detalleOrden;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_personal_extractor")
    private PersonalLaboratorio personalExtractor;
}