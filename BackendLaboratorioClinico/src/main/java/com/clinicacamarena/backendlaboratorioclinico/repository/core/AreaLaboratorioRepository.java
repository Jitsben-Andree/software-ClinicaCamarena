package com.clinicacamarena.backendlaboratorioclinico.repository.core;
import com.clinicacamarena.backendlaboratorioclinico.model.core.AreaLaboratorio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AreaLaboratorioRepository extends JpaRepository<AreaLaboratorio, Integer> {}

