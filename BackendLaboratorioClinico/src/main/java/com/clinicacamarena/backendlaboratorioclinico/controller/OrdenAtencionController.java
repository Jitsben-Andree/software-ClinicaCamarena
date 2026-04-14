package com.clinicacamarena.backendlaboratorioclinico.controller;

import com.clinicacamarena.backendlaboratorioclinico.dto.request.OrdenAtencionRequestDTO;
import com.clinicacamarena.backendlaboratorioclinico.dto.response.OrdenAtencionResponseDTO;
import com.clinicacamarena.backendlaboratorioclinico.service.OrdenAtencionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ordenes")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class OrdenAtencionController {

    private final OrdenAtencionService ordenService;

    @PostMapping("/crear")
    public ResponseEntity<OrdenAtencionResponseDTO> crearOrden(@Valid @RequestBody OrdenAtencionRequestDTO requestDTO) {
        return new ResponseEntity<>(ordenService.crearOrden(requestDTO), HttpStatus.CREATED);
    }
}