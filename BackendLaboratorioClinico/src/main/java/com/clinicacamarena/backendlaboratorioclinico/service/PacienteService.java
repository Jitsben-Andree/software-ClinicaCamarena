package com.clinicacamarena.backendlaboratorioclinico.service;

import com.clinicacamarena.backendlaboratorioclinico.dto.request.PacienteActualizarRequestDTO;
import com.clinicacamarena.backendlaboratorioclinico.dto.request.PacienteRegistroRequestDTO;
import com.clinicacamarena.backendlaboratorioclinico.dto.response.PacienteResponseDTO;

import java.util.List;

public interface PacienteService {

    PacienteResponseDTO registrarPaciente(PacienteRegistroRequestDTO requestDTO);

    //para q listemos a todos
    List<PacienteResponseDTO> obtenerTodos();

    PacienteResponseDTO actualizarPaciente(Integer id, PacienteActualizarRequestDTO requestDTO);
}
