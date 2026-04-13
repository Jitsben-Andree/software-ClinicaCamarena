package com.clinicacamarena.backendlaboratorioclinico.controller;

import com.clinicacamarena.backendlaboratorioclinico.dto.request.LoginRequestDTO;
import com.clinicacamarena.backendlaboratorioclinico.dto.response.AuthResponseDTO;
import com.clinicacamarena.backendlaboratorioclinico.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*") // Permite a Angular conectarse
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;
    // el endpoint apra iniciar secion sera post: http://localhost:8080/api/auth/login

    @PostMapping("/login")
    public ResponseEntity<AuthResponseDTO> login(@Valid @RequestBody LoginRequestDTO request) {

        // llama al servicio, verifica contraseña y genera el token
        AuthResponseDTO response = authService.login(request);

        // Retorna HTTP 200 (OK) con el token
        return ResponseEntity.ok(response);
    }
}
