export interface ExamenResponseDTO {
    idExamen: number;
    codigoInterno: string;
    nombreExamen: string;
    precioVigente: number;
    tiempoEstimadoHoras: number;
    nombreArea: string;
    idArea: number;
}

export interface ExamenRegistroRequestDTO {
    codigoInterno: string;
    nombreExamen: string;
    precioVigente: number;
    tiempoEstimadoHoras: number | null;
    idArea: number;
}