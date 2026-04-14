package com.clinicacamarena.backendlaboratorioclinico.controller;

import com.clinicacamarena.backendlaboratorioclinico.dto.request.PacienteActualizarRequestDTO;
import com.clinicacamarena.backendlaboratorioclinico.dto.request.PacienteRegistroRequestDTO;
import com.clinicacamarena.backendlaboratorioclinico.dto.response.PacienteResponseDTO;
import com.clinicacamarena.backendlaboratorioclinico.service.PacienteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pacientes")
@CrossOrigin(origins = "*") // equipo tener en cuenta q esto tenemos q cambair, xq solo es pra desarrollo, nos permite entradas de cualquier api x asi decirlo, solo para probar con postman

@RequiredArgsConstructor
public class PacienteController {

    private final PacienteService pacienteService;
    // el endpoint para registara paciente sera POST http://localhost:8080/api/pacientes/registrar

    @PostMapping("/registrar")
    public ResponseEntity<PacienteResponseDTO> registrarPaciente(@Valid @RequestBody PacienteRegistroRequestDTO requestDTO) {

        // Llamamos a la lógica de negocio que creamos en el Service
        PacienteResponseDTO response = pacienteService.registrarPaciente(requestDTO);

        // Devolvemos la respuesta exitosa con un código HTTP 201 (Created)
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
    // para q listemos a todos los pacientes , con GET http://localhost:8080/api/pacientes/lista
    @GetMapping("/lista")
    public ResponseEntity<List<PacienteResponseDTO>> obtenerTodos() {
        List<PacienteResponseDTO> pacientes = pacienteService.obtenerTodos();
        return ResponseEntity.ok(pacientes);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PacienteResponseDTO> actualizarPaciente(
            @PathVariable Integer id,
            @Valid @RequestBody PacienteActualizarRequestDTO requestDTO) {
        return ResponseEntity.ok(pacienteService.actualizarPaciente(id, requestDTO));
    }
}