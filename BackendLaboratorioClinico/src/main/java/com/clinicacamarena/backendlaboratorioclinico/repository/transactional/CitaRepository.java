package com.clinicacamarena.backendlaboratorioclinico.repository.transactional;

import com.clinicacamarena.backendlaboratorioclinico.model.transactional.Cita;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface CitaRepository extends JpaRepository<Cita, Integer> {
    // Buscar citas por fecha y estado
    List<Cita> findByFechaProgramadaAndEstadoFlujoOrderByHoraProgramadaAsc(LocalDate fecha, String estado);
}
