package com.clinicacamarena.backendlaboratorioclinico.service;

import com.clinicacamarena.backendlaboratorioclinico.dto.request.PacienteRegistroRequestDTO;
import com.clinicacamarena.backendlaboratorioclinico.dto.response.PacienteResponseDTO;

public interface PacienteService {

    PacienteResponseDTO registrarPaciente(PacienteRegistroRequestDTO requestDTO);

}
