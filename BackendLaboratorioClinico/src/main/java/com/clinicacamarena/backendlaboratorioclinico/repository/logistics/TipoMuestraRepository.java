package com.clinicacamarena.backendlaboratorioclinico.repository.logistics;

import com.clinicacamarena.backendlaboratorioclinico.model.logistics.TipoMuestra;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TipoMuestraRepository extends JpaRepository<TipoMuestra, Integer> {
}