export interface PacienteResponseDTO {
    idPaciente: number;
    dni: string;
    nombreCompleto: string;
    fechaNacimiento: string;
    celular: string;
    correoContacto: string;
    idUsuarioAsociado: number | null;
    // Nuevos campos
    nombres: string;
    apellidoPaterno: string;
    apellidoMaterno: string;
    sexoBiologico: string;
}

export interface PacienteRegistroRequestDTO {
    dni: string;
    nombres: string;
    apellidoPaterno: string;
    apellidoMaterno: string;
    fechaNacimiento: string;
    sexoBiologico: string;
    celular: string;
    correoContacto: string;
    password?: string;
}