package com.clinicacamarena.backendlaboratorioclinico.repository.billing;
import com.clinicacamarena.backendlaboratorioclinico.model.billing.ComprobantePago;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ComprobantePagoRepository extends JpaRepository<ComprobantePago, Integer> {
    long count(); // Para el número de boleta
}
