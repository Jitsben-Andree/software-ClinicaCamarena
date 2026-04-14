package com.clinicacamarena.backendlaboratorioclinico.dto.request;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.math.BigDecimal;

@Data
public class DetalleOrdenRequestDTO {
    @NotNull(message = "El ID del examen es obligatorio")
    private Integer idExamen;

    @NotNull(message = "El precio es obligatorio")
    private BigDecimal precioHistorico; // Guardamos el precio al momento de la venta
}
