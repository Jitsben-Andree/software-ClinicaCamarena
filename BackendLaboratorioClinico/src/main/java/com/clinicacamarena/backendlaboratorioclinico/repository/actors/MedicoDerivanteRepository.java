package com.clinicacamarena.backendlaboratorioclinico.repository.actors;
import com.clinicacamarena.backendlaboratorioclinico.model.actors.MedicoDerivante;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MedicoDerivanteRepository extends JpaRepository<MedicoDerivante, Integer> {}
