package com.clinicacamarena.backendlaboratorioclinico.service.impl;

import com.clinicacamarena.backendlaboratorioclinico.dto.request.PacienteActualizarRequestDTO;
import com.clinicacamarena.backendlaboratorioclinico.dto.request.PacienteRegistroRequestDTO;
import com.clinicacamarena.backendlaboratorioclinico.dto.response.PacienteResponseDTO;
import com.clinicacamarena.backendlaboratorioclinico.model.actors.Paciente;
import com.clinicacamarena.backendlaboratorioclinico.model.security.Rol;
import com.clinicacamarena.backendlaboratorioclinico.model.security.Usuario;
import com.clinicacamarena.backendlaboratorioclinico.repository.actors.PacienteRepository;
import com.clinicacamarena.backendlaboratorioclinico.repository.security.RolRepository;
import com.clinicacamarena.backendlaboratorioclinico.repository.security.UsuarioRepository;
import com.clinicacamarena.backendlaboratorioclinico.service.PacienteService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PacienteServiceImpl implements PacienteService {


    // inyectamos los repositorios  y el encriptador de contraseñas
    private final PacienteRepository pacienteRepository;
    private final UsuarioRepository usuarioRepository;
    private final RolRepository rolRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    @Transactional // essto para asegura que si algo falla, no se guarde nada a medias oseaaaaa: (Rollback)
    public PacienteResponseDTO registrarPaciente(PacienteRegistroRequestDTO requestDTO) {

        // valdiamos para evitar duplicados en el registro
        if (pacienteRepository.existsByDni(requestDTO.getDni())) {
            throw new RuntimeException("Error: Ya existe un paciente con el DNI " + requestDTO.getDni());
        }
        if (usuarioRepository.existsByCorreo(requestDTO.getCorreoContacto())) {
            throw new RuntimeException("Error: El correo " + requestDTO.getCorreoContacto() + " ya está en uso.");
        }

        //buscar el Rol "Paciente" en la BD, si no existe, lanzamos un error.
        Rol rolPaciente = rolRepository.findByNombreRol("Paciente")
                .orElseThrow(() -> new RuntimeException("Error: El rol 'Paciente' no existe en la base de datos."));

        // crear y guardar el Usuario para la cuenta web
        Usuario nuevoUsuario = Usuario.builder()
                .correo(requestDTO.getCorreoContacto())
                .passwordHash(passwordEncoder.encode(requestDTO.getPassword())) // contraseñaaa encriptada no olvidar equipo
                .estadoCuenta("ACTIVO")
                .rol(rolPaciente)
                .build();

        Usuario usuarioGuardado = usuarioRepository.save(nuevoUsuario);

        // crear y guardar los datos del Paciente, enlazándolo con su Usuario
        Paciente nuevoPaciente = Paciente.builder()
                .dni(requestDTO.getDni())
                .nombres(requestDTO.getNombres())
                .apellidoPaterno(requestDTO.getApellidoPaterno())
                .apellidoMaterno(requestDTO.getApellidoMaterno())
                .fechaNacimiento(requestDTO.getFechaNacimiento())
                .sexoBiologico(requestDTO.getSexoBiologico())
                .celular(requestDTO.getCelular())
                .correoContacto(requestDTO.getCorreoContacto())
                .usuario(usuarioGuardado) // puente principal equipo para enlazar
                .build();

        Paciente pacienteGuardado = pacienteRepository.save(nuevoPaciente);

        // Mapeamos y devolvemos el DTO de respuesta, sin exponer la contra
        return PacienteResponseDTO.builder()
                .idPaciente(pacienteGuardado.getIdPaciente())
                .dni(pacienteGuardado.getDni())
                .nombreCompleto(pacienteGuardado.getNombres() + " " + pacienteGuardado.getApellidoPaterno() + " " + (pacienteGuardado.getApellidoMaterno() != null ? pacienteGuardado.getApellidoMaterno() : ""))
                .fechaNacimiento(pacienteGuardado.getFechaNacimiento())
                .celular(pacienteGuardado.getCelular())
                .correoContacto(pacienteGuardado.getCorreoContacto())
                .idUsuarioAsociado(usuarioGuardado.getIdUsuario())
                .build();
    }

    @Override
    @Transactional(readOnly = true) // readOnly mejora el rendimiento porque solo vamos a leer datos
    public List<PacienteResponseDTO> obtenerTodos() {

        // 1. Buscamos todos los pacientes en la Base de Datos
        List<Paciente> pacientesBD = pacienteRepository.findAll();

        // 2. Convertimos cada Paciente a un PacienteResponseDTO para enviarlo seguro
        return pacientesBD.stream().map(paciente ->
                PacienteResponseDTO.builder()
                        .idPaciente(paciente.getIdPaciente())
                        .dni(paciente.getDni())
                        .nombreCompleto(paciente.getNombres() + " " + paciente.getApellidoPaterno() + " " + (paciente.getApellidoMaterno() != null ? paciente.getApellidoMaterno() : ""))
                        .fechaNacimiento(paciente.getFechaNacimiento())
                        .celular(paciente.getCelular())
                        .correoContacto(paciente.getCorreoContacto())
                        .idUsuarioAsociado(paciente.getUsuario() != null ? paciente.getUsuario().getIdUsuario() : null)
                        .build()
        ).toList();
    }


    @Override
    @Transactional
    public PacienteResponseDTO actualizarPaciente(Integer id, PacienteActualizarRequestDTO requestDTO) {
        Paciente paciente = pacienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Paciente no encontrado"));

        paciente.setDni(requestDTO.getDni());
        paciente.setNombres(requestDTO.getNombres());
        paciente.setApellidoPaterno(requestDTO.getApellidoPaterno());
        paciente.setApellidoMaterno(requestDTO.getApellidoMaterno());
        paciente.setFechaNacimiento(requestDTO.getFechaNacimiento());
        paciente.setSexoBiologico(requestDTO.getSexoBiologico());
        paciente.setCelular(requestDTO.getCelular());
        paciente.setCorreoContacto(requestDTO.getCorreoContacto());

        if (paciente.getUsuario() != null) {
            paciente.getUsuario().setCorreo(requestDTO.getCorreoContacto());
        }

        Paciente pacienteGuardado = pacienteRepository.save(paciente);

        return PacienteResponseDTO.builder()
                .idPaciente(pacienteGuardado.getIdPaciente())
                .dni(pacienteGuardado.getDni())
                .nombreCompleto(pacienteGuardado.getNombres() + " " + pacienteGuardado.getApellidoPaterno())
                .fechaNacimiento(pacienteGuardado.getFechaNacimiento())
                .celular(pacienteGuardado.getCelular())
                .correoContacto(pacienteGuardado.getCorreoContacto())
                .nombres(pacienteGuardado.getNombres())
                .apellidoPaterno(pacienteGuardado.getApellidoPaterno())
                .apellidoMaterno(pacienteGuardado.getApellidoMaterno())
                .sexoBiologico(pacienteGuardado.getSexoBiologico())
                .build();
    }
}
