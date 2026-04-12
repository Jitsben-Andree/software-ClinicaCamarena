package com.clinicacamarena.backendlaboratorioclinico.repository.security;

import com.clinicacamarena.backendlaboratorioclinico.model.security.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {

    // busamos el correo
    Optional<Usuario> findByCorreo(String correo);

    // esto es para validar q 2 personitas no se logueen al mismo tiempo
    boolean existsByCorreo(String correo);
}