package com.clinicacamarena.backendlaboratorioclinico.service;

import com.clinicacamarena.backendlaboratorioclinico.dto.response.CitaPendienteResponseDTO;
import com.clinicacamarena.backendlaboratorioclinico.dto.response.MuestraGeneradaResponseDTO;
import java.util.List;

public interface TomaMuestraService {
    List<CitaPendienteResponseDTO> obtenerPacientesEnEsperaHoy();
    List<MuestraGeneradaResponseDTO> registrarTomaDeMuestra(Integer idCita);
}
