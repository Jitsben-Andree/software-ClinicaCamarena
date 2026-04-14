package com.clinicacamarena.backendlaboratorioclinico.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class MuestraGeneradaResponseDTO {
    private String codigoBarras;
    private String nombreExamen; // Para que el técnico sepa a qué examen pertenece el tubo
    private String tipoTubo; // Ej. "Tubo Tapa Roja" (Lo simularemos por ahora)
}