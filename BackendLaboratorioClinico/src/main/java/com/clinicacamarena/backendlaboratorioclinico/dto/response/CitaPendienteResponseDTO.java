package com.clinicacamarena.backendlaboratorioclinico.dto.response;

import lombok.Builder;
import lombok.Data;
import java.time.LocalTime;

@Data
@Builder
public class CitaPendienteResponseDTO {
    private Integer idCita;
    private String nombrePaciente;
    private String dniPaciente;
    private LocalTime horaProgramada;
    private String codigoOrden;
    private Integer cantidadExamenes;
}
