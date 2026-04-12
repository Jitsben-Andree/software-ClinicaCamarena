package com.clinicacamarena.backendlaboratorioclinico.repository.security;

import com.clinicacamarena.backendlaboratorioclinico.model.security.Rol;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RolRepository extends JpaRepository<Rol, Integer> {

    // consultaa para jalar el rol
    Optional<Rol> findByNombreRol(String nombreRol);
}