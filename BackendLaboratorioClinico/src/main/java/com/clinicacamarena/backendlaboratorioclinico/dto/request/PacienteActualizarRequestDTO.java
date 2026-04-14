package com.clinicacamarena.backendlaboratorioclinico.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

@Data
public class PacienteActualizarRequestDTO {
    @NotBlank(message = "El DNI es obligatorio")
    private String dni;

    @NotBlank(message = "El nombre es obligatorio")
    private String nombres;

    @NotBlank(message = "El apellido paterno es obligatorio")
    private String apellidoPaterno;

    private String apellidoMaterno;

    @NotNull(message = "La fecha de nacimiento es obligatoria")
    private LocalDate fechaNacimiento;

    @NotBlank(message = "El sexo biológico es obligatorio")
    private String sexoBiologico;

    private String celular;

    @NotBlank(message = "El correo de contacto es obligatorio")
    @Email(message = "El formato del correo no es válido")
    private String correoContacto;
}
