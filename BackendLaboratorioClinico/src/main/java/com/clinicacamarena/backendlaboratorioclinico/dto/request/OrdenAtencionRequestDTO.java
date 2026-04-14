package com.clinicacamarena.backendlaboratorioclinico.dto.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Data
public class OrdenAtencionRequestDTO {

    @NotNull(message = "El ID del paciente es obligatorio")
    private Integer idPaciente;

    private Integer idMedicoDerivante;

    // capos cita y pago
    @NotBlank(message = "El tipo de atención es obligatorio")
    private String tipoAtencion; // "INMEDIATA" o "PROGRAMADA"

    private LocalDate fechaCita;
    private LocalTime horaCita;

    @NotBlank(message = "El método de pago es obligatorio")
    private String metodoPago;


    @NotEmpty(message = "La orden debe tener al menos un examen")
    @Valid
    private List<DetalleOrdenRequestDTO> detalles;
}