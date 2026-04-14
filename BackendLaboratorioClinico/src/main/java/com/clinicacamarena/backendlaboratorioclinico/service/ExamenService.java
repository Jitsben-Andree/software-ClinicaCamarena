package com.clinicacamarena.backendlaboratorioclinico.service;

import com.clinicacamarena.backendlaboratorioclinico.dto.request.ExamenRegistroRequestDTO;
import com.clinicacamarena.backendlaboratorioclinico.dto.response.ExamenResponseDTO;
import java.util.List;

public interface ExamenService {
    List<ExamenResponseDTO> obtenerTodos();
    ExamenResponseDTO registrarExamen(ExamenRegistroRequestDTO requestDTO);
}

