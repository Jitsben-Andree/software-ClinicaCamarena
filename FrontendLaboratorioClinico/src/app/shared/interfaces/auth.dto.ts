
// lo que angular envia al backend
export interface LoginRequestDTO {
    correo: string;
    password: string;
}

// lo que Spring Boot nos devuelve (incluyendo el Token JWT)
export interface AuthResponseDTO {
    token: string;
    idUsuario: number;
    correo: string;
    rol: string;
}