package com.clinicacamarena.backendlaboratorioclinico.service;
import com.clinicacamarena.backendlaboratorioclinico.dto.request.OrdenAtencionRequestDTO;
import com.clinicacamarena.backendlaboratorioclinico.dto.response.OrdenAtencionResponseDTO;

public interface OrdenAtencionService {
    OrdenAtencionResponseDTO crearOrden(OrdenAtencionRequestDTO requestDTO);
}