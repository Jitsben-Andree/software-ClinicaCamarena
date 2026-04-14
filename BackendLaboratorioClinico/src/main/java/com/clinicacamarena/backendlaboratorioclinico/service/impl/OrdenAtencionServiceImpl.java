package com.clinicacamarena.backendlaboratorioclinico.service.impl;

import com.clinicacamarena.backendlaboratorioclinico.dto.request.OrdenAtencionRequestDTO;
import com.clinicacamarena.backendlaboratorioclinico.dto.response.OrdenAtencionResponseDTO;
import com.clinicacamarena.backendlaboratorioclinico.model.actors.MedicoDerivante;
import com.clinicacamarena.backendlaboratorioclinico.model.actors.Paciente;
import com.clinicacamarena.backendlaboratorioclinico.model.billing.ComprobantePago;
import com.clinicacamarena.backendlaboratorioclinico.model.billing.TransaccionPago;
import com.clinicacamarena.backendlaboratorioclinico.model.core.CatalogoExamen;
import com.clinicacamarena.backendlaboratorioclinico.model.transactional.Cita;
import com.clinicacamarena.backendlaboratorioclinico.model.transactional.DetalleOrden;
import com.clinicacamarena.backendlaboratorioclinico.model.transactional.OrdenAtencion;
import com.clinicacamarena.backendlaboratorioclinico.repository.actors.MedicoDerivanteRepository;
import com.clinicacamarena.backendlaboratorioclinico.repository.actors.PacienteRepository;
import com.clinicacamarena.backendlaboratorioclinico.repository.billing.ComprobantePagoRepository;
import com.clinicacamarena.backendlaboratorioclinico.repository.billing.TransaccionPagoRepository;
import com.clinicacamarena.backendlaboratorioclinico.repository.core.CatalogoExamenRepository;
import com.clinicacamarena.backendlaboratorioclinico.repository.transactional.CitaRepository;
import com.clinicacamarena.backendlaboratorioclinico.repository.transactional.OrdenAtencionRepository;
import com.clinicacamarena.backendlaboratorioclinico.service.OrdenAtencionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrdenAtencionServiceImpl implements OrdenAtencionService {

    private final OrdenAtencionRepository ordenRepository;
    private final PacienteRepository pacienteRepository;
    private final CatalogoExamenRepository examenRepository;
    private final MedicoDerivanteRepository medicoRepository;

    // NUEVAS INYECCIONES
    private final CitaRepository citaRepository;
    private final ComprobantePagoRepository comprobanteRepository;
    private final TransaccionPagoRepository transaccionRepository;

    @Override
    @Transactional // ¡TODO O NADA!
    public OrdenAtencionResponseDTO crearOrden(OrdenAtencionRequestDTO requestDTO) {

        // 1. Validar Paciente
        Paciente paciente = pacienteRepository.findById(requestDTO.getIdPaciente())
                .orElseThrow(() -> new RuntimeException("Paciente no encontrado"));

        MedicoDerivante medico = null;
        if (requestDTO.getIdMedicoDerivante() != null) {
            medico = medicoRepository.findById(requestDTO.getIdMedicoDerivante()).orElse(null);
        }

        // 2. Crear Cabecera de la Orden
        String codigoOrden = String.format("ORD-%s-%04d", LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy")), ordenRepository.count() + 1);
        OrdenAtencion nuevaOrden = OrdenAtencion.builder()
                .codigoOrden(codigoOrden)
                .fechaCreacion(LocalDateTime.now())
                .estadoGeneral("REGISTRADA")
                .paciente(paciente)
                .medicoDerivante(medico)
                .detalles(new ArrayList<>())
                .build();

        // 3. Procesar Detalles y Calcular Total
        BigDecimal totalGeneral = BigDecimal.ZERO;

        List<DetalleOrden> listaDetalles = requestDTO.getDetalles().stream().map(detalleReq -> {
            CatalogoExamen examen = examenRepository.findById(detalleReq.getIdExamen())
                    .orElseThrow(() -> new RuntimeException("Examen no encontrado"));
            return DetalleOrden.builder()
                    .precioHistorico(detalleReq.getPrecioHistorico())
                    .examen(examen)
                    .ordenAtencion(nuevaOrden)
                    .build();
        }).toList();

        nuevaOrden.getDetalles().addAll(listaDetalles);

        for (DetalleOrden d : listaDetalles) {
            totalGeneral = totalGeneral.add(d.getPrecioHistorico());
        }

        // GUARDAMOS LA ORDEN PRIMERO (Para tener su ID)
        OrdenAtencion ordenGuardada = ordenRepository.save(nuevaOrden);

        // 4. Módulo Facturación: Crear Comprobante y Pago
        BigDecimal subtotal = totalGeneral.divide(BigDecimal.valueOf(1.18), 2, RoundingMode.HALF_UP);
        BigDecimal igv = totalGeneral.subtract(subtotal);

        String correlativoBoleta = String.format("%08d", comprobanteRepository.count() + 1);

        ComprobantePago comprobante = ComprobantePago.builder()
                .tipoComprobante("BOLETA")
                .serie("B001")
                .correlativo(correlativoBoleta)
                .fechaEmision(LocalDateTime.now())
                .subtotal(subtotal)
                .igv(igv)
                .totalGeneral(totalGeneral)
                .estado("PAGADO")
                .ordenAtencion(ordenGuardada)
                .build();

        ComprobantePago comprobanteGuardado = comprobanteRepository.save(comprobante);

        TransaccionPago pago = TransaccionPago.builder()
                .montoPagado(totalGeneral)
                .fechaPago(LocalDateTime.now())
                .metodoPago(requestDTO.getMetodoPago()) // Efectivo, Yape, etc.
                .comprobantePago(comprobanteGuardado)
                .build();
        transaccionRepository.save(pago);

        // 5. Módulo Logística: Agendar la Cita
        LocalDate fechaCita = requestDTO.getTipoAtencion().equals("PROGRAMADA") ? requestDTO.getFechaCita() : LocalDate.now();
        LocalTime horaCita = requestDTO.getTipoAtencion().equals("PROGRAMADA") ? requestDTO.getHoraCita() : LocalTime.now();

        Cita cita = Cita.builder()
                .fechaProgramada(fechaCita)
                .horaProgramada(horaCita)
                .estadoFlujo("ESPERANDO_TOMA_MUESTRA")
                .ordenAtencion(ordenGuardada)
                .build();
        citaRepository.save(cita);

        // 6. Retornar Respuesta
        return OrdenAtencionResponseDTO.builder()
                .idOrden(ordenGuardada.getIdOrden())
                .codigoOrden(ordenGuardada.getCodigoOrden())
                .fechaCreacion(ordenGuardada.getFechaCreacion())
                .estadoGeneral(ordenGuardada.getEstadoGeneral())
                .nombrePaciente(paciente.getNombres() + " " + paciente.getApellidoPaterno())
                .cantidadExamenes(ordenGuardada.getDetalles().size())
                .build();
    }
}