export interface CitaPendienteResponseDTO {
    idCita: number;
    nombrePaciente: string;
    dniPaciente: string;
    horaProgramada: string;
    codigoOrden: string;
    cantidadExamenes: number;
}

export interface MuestraGeneradaResponseDTO {
    codigoBarras: string;
    nombreExamen: string;
    tipoTubo: string;
}