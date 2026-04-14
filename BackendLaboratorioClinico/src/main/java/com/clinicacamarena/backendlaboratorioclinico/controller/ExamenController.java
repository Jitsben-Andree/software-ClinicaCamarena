package com.clinicacamarena.backendlaboratorioclinico.controller;

import com.clinicacamarena.backendlaboratorioclinico.dto.request.ExamenRegistroRequestDTO;
import com.clinicacamarena.backendlaboratorioclinico.dto.response.ExamenResponseDTO;
import com.clinicacamarena.backendlaboratorioclinico.service.ExamenService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/examenes")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class ExamenController {

    private final ExamenService examenService;
    // aqui usaremos el http://localhost:8080/api/examenes/lista

    @GetMapping("/lista")
    public ResponseEntity<List<ExamenResponseDTO>> obtenerTodos() {
        return ResponseEntity.ok(examenService.obtenerTodos());
    }

    @PostMapping("/registrar")
    public ResponseEntity<ExamenResponseDTO> registrarExamen(@Valid @RequestBody ExamenRegistroRequestDTO requestDTO) {
        return new ResponseEntity<>(examenService.registrarExamen(requestDTO), org.springframework.http.HttpStatus.CREATED);
    }
}

