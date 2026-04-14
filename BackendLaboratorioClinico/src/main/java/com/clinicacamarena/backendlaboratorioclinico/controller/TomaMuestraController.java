package com.clinicacamarena.backendlaboratorioclinico.controller;

import com.clinicacamarena.backendlaboratorioclinico.dto.response.CitaPendienteResponseDTO;
import com.clinicacamarena.backendlaboratorioclinico.dto.response.MuestraGeneradaResponseDTO;
import com.clinicacamarena.backendlaboratorioclinico.service.TomaMuestraService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/toma-muestras")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class TomaMuestraController {

    private final TomaMuestraService tomaMuestraService;

    @GetMapping("/pendientes")
    public ResponseEntity<List<CitaPendienteResponseDTO>> obtenerPendientes() {
        return ResponseEntity.ok(tomaMuestraService.obtenerPacientesEnEsperaHoy());
    }

    @PostMapping("/atender/{idCita}")
    public ResponseEntity<List<MuestraGeneradaResponseDTO>> atenderCita(@PathVariable Integer idCita) {
        return ResponseEntity.ok(tomaMuestraService.registrarTomaDeMuestra(idCita));
    }
}
