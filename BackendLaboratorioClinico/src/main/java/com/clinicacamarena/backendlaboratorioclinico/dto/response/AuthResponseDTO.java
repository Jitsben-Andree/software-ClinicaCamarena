package com.clinicacamarena.backendlaboratorioclinico.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class AuthResponseDTO {
    // esta sera la llave digital q enviaremos a angular, a nuestro frontend
    private String token;
    private Integer idUsuario;
    private String correo;
    private String rol;
}
