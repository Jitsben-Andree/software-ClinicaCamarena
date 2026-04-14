package com.clinicacamarena.backendlaboratorioclinico.repository.core;


import com.clinicacamarena.backendlaboratorioclinico.model.logistics.MuestraFisica;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MuestraFisicaRepository extends JpaRepository<MuestraFisica, Integer> {
    long count(); // Para generar el correlativo del código de barras
}
