package com.clinicacamarena.backendlaboratorioclinico.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.time.LocalDate;

@Data
public class PacienteRegistroRequestDTO {
    //esto para recibir los datos para registrar a un aciente y crear su usuario a web al msimo tiempo

    //datos del paciente
    @NotBlank(message = "El DNI es obligatorio")
    @Size(min = 8, max = 15, message = "El DNI debe tener entre 8 y 15 caracteres")
    private String dni;

    @NotBlank(message = "El nombre es obligatorio")
    private String nombres;

    @NotBlank(message = "El apellido paterno es obligatorio")
    private String apellidoPaterno;

    private String apellidoMaterno;

    @NotNull(message = "La fecha de nacimiento es obligatoria")
    private LocalDate fechaNacimiento;

    @NotBlank(message = "El sexo biológico es obligatorio (M/F)")
    @Size(min = 1, max = 1)
    private String sexoBiologico;

    private String celular;


    //datos para la creacion de l ususario en la paginba web
    @NotBlank(message = "El correo de contacto es obligatorio")
    @Email(message = "El formato del correo no es válido")
    private String correoContacto;

    @NotBlank(message = "La contraseña es obligatoria para crear la cuenta web")
    @Size(min = 6, message = "La contraseña debe tener al menos 6 caracteres")
    private String password;
}