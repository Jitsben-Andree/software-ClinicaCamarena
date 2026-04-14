package com.clinicacamarena.backendlaboratorioclinico.dto.request;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.math.BigDecimal;

@Data
public class ExamenRegistroRequestDTO {
    @NotBlank(message = "El código es obligatorio")
    private String codigoInterno;
    @NotBlank(message = "El nombre es obligatorio")
    private String nombreExamen;
    @NotNull(message = "El precio es obligatorio")
    private BigDecimal precioVigente;
    private Integer tiempoEstimadoHoras;
    @NotNull(message = "El área es obligatoria")
    private Integer idArea;
}
