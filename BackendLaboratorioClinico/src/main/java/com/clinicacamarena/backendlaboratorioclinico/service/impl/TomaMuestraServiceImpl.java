package com.clinicacamarena.backendlaboratorioclinico.service.impl;

import com.clinicacamarena.backendlaboratorioclinico.dto.response.CitaPendienteResponseDTO;
import com.clinicacamarena.backendlaboratorioclinico.dto.response.MuestraGeneradaResponseDTO;
import com.clinicacamarena.backendlaboratorioclinico.model.logistics.MuestraFisica;
import com.clinicacamarena.backendlaboratorioclinico.model.logistics.TipoMuestra;
import com.clinicacamarena.backendlaboratorioclinico.model.transactional.Cita;
import com.clinicacamarena.backendlaboratorioclinico.model.transactional.DetalleOrden;
import com.clinicacamarena.backendlaboratorioclinico.repository.core.MuestraFisicaRepository;
import com.clinicacamarena.backendlaboratorioclinico.repository.logistics.TipoMuestraRepository;
import com.clinicacamarena.backendlaboratorioclinico.repository.transactional.CitaRepository;
import com.clinicacamarena.backendlaboratorioclinico.service.TomaMuestraService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TomaMuestraServiceImpl implements TomaMuestraService {

    private final CitaRepository citaRepository;
    private final MuestraFisicaRepository muestraRepository;

    // ¡NUEVO! Inyectamos el repositorio de los tubos
    private final TipoMuestraRepository tipoMuestraRepository;

    @Override
    @Transactional(readOnly = true)
    public List<CitaPendienteResponseDTO> obtenerPacientesEnEsperaHoy() {
        List<Cita> citasHoy = citaRepository.findByFechaProgramadaAndEstadoFlujoOrderByHoraProgramadaAsc(
                LocalDate.now(), "ESPERANDO_TOMA_MUESTRA");

        return citasHoy.stream().map(cita -> CitaPendienteResponseDTO.builder()
                .idCita(cita.getIdCita())
                .nombrePaciente(cita.getOrdenAtencion().getPaciente().getNombres() + " " + cita.getOrdenAtencion().getPaciente().getApellidoPaterno())
                .dniPaciente(cita.getOrdenAtencion().getPaciente().getDni())
                .horaProgramada(cita.getHoraProgramada())
                .codigoOrden(cita.getOrdenAtencion().getCodigoOrden())
                .cantidadExamenes(cita.getOrdenAtencion().getDetalles().size())
                .build()
        ).toList();
    }

    @Override
    @Transactional
    public List<MuestraGeneradaResponseDTO> registrarTomaDeMuestra(Integer idCita) {

        Cita cita = citaRepository.findById(idCita)
                .orElseThrow(() -> new RuntimeException("Cita no encontrada"));

        if (!cita.getEstadoFlujo().equals("ESPERANDO_TOMA_MUESTRA")) {
            throw new RuntimeException("La cita no está en espera de toma de muestra");
        }

        cita.setEstadoFlujo("MUESTRA_TOMADA");
        citaRepository.save(cita);

        // Traemos de la BD nuestros tipos de tubo que insertamos en pgAdmin
        TipoMuestra tipoTuboLila = tipoMuestraRepository.findById(1).orElseThrow();
        TipoMuestra tipoTuboRojo = tipoMuestraRepository.findById(2).orElseThrow();

        List<MuestraGeneradaResponseDTO> respuestas = new ArrayList<>();
        String anioActual = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy"));

        for (DetalleOrden detalle : cita.getOrdenAtencion().getDetalles()) {
            long correlativo = muestraRepository.count() + 1;
            String codigoBarras = String.format("BAR-%s-%06d", anioActual, correlativo);

            // Elegimos el tubo dependiendo del área del examen
            boolean esHematologia = detalle.getExamen().getAreaLaboratorio().getNombre().equals("Hematología");
            TipoMuestra tuboAsignado = esHematologia ? tipoTuboLila : tipoTuboRojo;

            MuestraFisica nuevaMuestra = MuestraFisica.builder()
                    .codigoBarras(codigoBarras)
                    .fechaHoraExtraccion(LocalDateTime.now())
                    .estadoMuestra("RECOLECTADA")
                    .detalleOrden(detalle)
                    .tipoMuestra(tuboAsignado)
                    .build();

            muestraRepository.save(nuevaMuestra);

            respuestas.add(MuestraGeneradaResponseDTO.builder()
                    .codigoBarras(codigoBarras)
                    .nombreExamen(detalle.getExamen().getNombreExamen())
                    .tipoTubo(tuboAsignado.getNombre())
                    .build());
        }

        return respuestas;
    }
}