// DTO para el detalle (cada examen agregado al carrito)
export interface DetalleOrdenRequestDTO {
    idExamen: number;
    precioHistorico: number;
}

export interface OrdenAtencionRequestDTO {
    idPaciente: number;
    idMedicoDerivante?: number | null;
    
    
    tipoAtencion: string; 
    fechaCita?: string | null;
    horaCita?: string | null;
    metodoPago: string; 
    
    detalles: DetalleOrdenRequestDTO[];
}

export interface OrdenAtencionResponseDTO {
    idOrden: number;
    codigoOrden: string;
    fechaCreacion: string;
    estadoGeneral: string;
    nombrePaciente: string;
    cantidadExamenes: number;
}