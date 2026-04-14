package com.clinicacamarena.backendlaboratorioclinico.service.impl;

import com.clinicacamarena.backendlaboratorioclinico.dto.request.ExamenRegistroRequestDTO;
import com.clinicacamarena.backendlaboratorioclinico.dto.response.ExamenResponseDTO;
import com.clinicacamarena.backendlaboratorioclinico.model.core.AreaLaboratorio;
import com.clinicacamarena.backendlaboratorioclinico.model.core.CatalogoExamen;
import com.clinicacamarena.backendlaboratorioclinico.repository.core.AreaLaboratorioRepository;
import com.clinicacamarena.backendlaboratorioclinico.repository.core.CatalogoExamenRepository;
import com.clinicacamarena.backendlaboratorioclinico.service.ExamenService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ExamenServiceImpl implements ExamenService {

    private final CatalogoExamenRepository examenRepository;
    private final AreaLaboratorioRepository areaLaboratorioRepository;

    @Override
    @Transactional(readOnly = true)
    public List<ExamenResponseDTO> obtenerTodos() {

        List<CatalogoExamen> examenesBD = examenRepository.findAll();

        return examenesBD.stream().map(examen ->
                ExamenResponseDTO.builder()
                        .idExamen(examen.getIdExamen())
                        .codigoInterno(examen.getCodigoInterno())
                        .nombreExamen(examen.getNombreExamen())
                        .precioVigente(examen.getPrecioVigente())
                        .tiempoEstimadoHoras(examen.getTiempoEstimadoHoras())
                        // Obtenemos el nombre del área (ej. "Hematología")
                        .nombreArea(examen.getAreaLaboratorio() != null ? examen.getAreaLaboratorio().getNombre() : "Sin Área")
                        .idArea(examen.getAreaLaboratorio() != null ? examen.getAreaLaboratorio().getIdArea() : null)
                        .build()
        ).toList();
    };
    @Override
    @Transactional
    public ExamenResponseDTO registrarExamen(ExamenRegistroRequestDTO requestDTO) {
        if (examenRepository.existsByCodigoInterno(requestDTO.getCodigoInterno())) {
            throw new RuntimeException("El código " + requestDTO.getCodigoInterno() + " ya existe.");
        }

        AreaLaboratorio area = areaLaboratorioRepository.findById(requestDTO.getIdArea())
                .orElseThrow(() -> new RuntimeException("Área no encontrada"));

        CatalogoExamen nuevoExamen = CatalogoExamen.builder()
                .codigoInterno(requestDTO.getCodigoInterno())
                .nombreExamen(requestDTO.getNombreExamen())
                .precioVigente(requestDTO.getPrecioVigente())
                .tiempoEstimadoHoras(requestDTO.getTiempoEstimadoHoras())
                .areaLaboratorio(area)
                .build();

        CatalogoExamen guardado = examenRepository.save(nuevoExamen);

        return ExamenResponseDTO.builder()
                .idExamen(guardado.getIdExamen())
                .codigoInterno(guardado.getCodigoInterno())
                .nombreExamen(guardado.getNombreExamen())
                .precioVigente(guardado.getPrecioVigente())
                .tiempoEstimadoHoras(guardado.getTiempoEstimadoHoras())
                .nombreArea(area.getNombre())
                .idArea(area.getIdArea())
                .build();
    }



}

