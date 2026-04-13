package com.clinicacamarena.backendlaboratorioclinico.service;

import com.clinicacamarena.backendlaboratorioclinico.dto.request.LoginRequestDTO;
import com.clinicacamarena.backendlaboratorioclinico.dto.response.AuthResponseDTO;

public interface AuthService {
    AuthResponseDTO login(LoginRequestDTO request);
}
