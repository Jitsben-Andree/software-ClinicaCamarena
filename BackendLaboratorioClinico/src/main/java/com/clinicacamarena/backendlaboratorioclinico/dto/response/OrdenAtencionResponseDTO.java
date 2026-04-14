package com.clinicacamarena.backendlaboratorioclinico.dto.response;
import lombok.Builder;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Builder
public class OrdenAtencionResponseDTO {
    private Integer idOrden;
    private String codigoOrden; // Ej. ORD-2026-0001
    private LocalDateTime fechaCreacion;
    private String estadoGeneral;
    private String nombrePaciente;
    private Integer cantidadExamenes;
}