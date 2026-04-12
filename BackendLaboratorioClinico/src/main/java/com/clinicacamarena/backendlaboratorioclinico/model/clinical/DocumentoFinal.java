package com.clinicacamarena.backendlaboratorioclinico.model.clinical;

import com.clinicacamarena.backendlaboratorioclinico.model.transactional.OrdenAtencion;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "documento_final")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DocumentoFinal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idDocumento;

    @Column(name = "ruta_pdf", nullable = false, length = 500)
    private String rutaPdf;

    @Column(name = "fecha_generacion", nullable = false)
    private LocalDateTime fechaGeneracion;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_orden", nullable = false, unique = true)
    private OrdenAtencion ordenAtencion;
}