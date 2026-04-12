package com.clinicacamarena.backendlaboratorioclinico.repository.actors;

import com.clinicacamarena.backendlaboratorioclinico.model.actors.Paciente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PacienteRepository extends JpaRepository<Paciente, Integer> {

    // para buscar el historial mediante el dni
    Optional<Paciente> findByDni(String dni);

    // para evitemos dni duplicados
    boolean existsByDni(String dni);

    // para buscar si el usuario ya esta enlazado a la pagina web
    Optional<Paciente> findByUsuario_IdUsuario(Integer idUsuario);
}