package com.clinicacamarena.backendlaboratorioclinico.dto.response;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;

@Data
@Builder
public class PacienteResponseDTO {
    //esto para enviasr los datos de manera segura hacia mi frontend sin expoenr contra  ni datos sensibles
    private Integer idPaciente;
    private String dni;

    // unimos nombres y apellidos en el servicio
    private String nombreCompleto;
    private LocalDate fechaNacimiento;
    private String celular;
    private String correoContacto;

    // Devolvemos el ID del usuario web por si el frontend necesita hacer validaciones
    private Integer idUsuarioAsociado;

    private String nombres;
    private String apellidoPaterno;
    private String apellidoMaterno;
    private String sexoBiologico;
}