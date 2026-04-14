package com.clinicacamarena.backendlaboratorioclinico.dto.response;

import lombok.Builder;
import lombok.Data;
import java.math.BigDecimal;

@Data
@Builder
public class ExamenResponseDTO {
    private Integer idExamen;
    private String codigoInterno;
    private String nombreExamen;
    private BigDecimal precioVigente;
    private Integer tiempoEstimadoHoras;
    private String nombreArea;
    private Integer idArea;
}
