package com.clinicacamarena.backendlaboratorioclinico.repository.billing;
import com.clinicacamarena.backendlaboratorioclinico.model.billing.TransaccionPago;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TransaccionPagoRepository extends JpaRepository<TransaccionPago, Integer> {}
