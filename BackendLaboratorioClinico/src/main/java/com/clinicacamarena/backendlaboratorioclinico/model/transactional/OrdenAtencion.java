package com.clinicacamarena.backendlaboratorioclinico.model.transactional;

import com.clinicacamarena.backendlaboratorioclinico.model.actors.Paciente;
import com.clinicacamarena.backendlaboratorioclinico.model.actors.MedicoDerivante;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "orden_atencion")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrdenAtencion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idOrden;

    @Column(name = "codigo_orden", nullable = false, unique = true, length = 50)
    private String codigoOrden;

    @Column(name = "fecha_creacion", nullable = false)
    private LocalDateTime fechaCreacion;

    @Column(name = "estado_general", nullable = false, length = 30)
    private String estadoGeneral;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_paciente", nullable = false)
    private Paciente paciente;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_medico_derivante")
    private MedicoDerivante medicoDerivante;

    @OneToMany(mappedBy = "ordenAtencion", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<DetalleOrden> detalles;
}