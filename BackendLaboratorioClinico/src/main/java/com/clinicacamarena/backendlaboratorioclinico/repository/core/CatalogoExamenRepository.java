package com.clinicacamarena.backendlaboratorioclinico.repository.core;

import com.clinicacamarena.backendlaboratorioclinico.model.core.CatalogoExamen;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CatalogoExamenRepository extends JpaRepository<CatalogoExamen, Integer> {

    // Para validar que no se dupliquen códigos
    boolean existsByCodigoInterno(String codigoInterno);

    // Para buscar un examen específico si es necesario
    Optional<CatalogoExamen> findByCodigoInterno(String codigoInterno);
}
