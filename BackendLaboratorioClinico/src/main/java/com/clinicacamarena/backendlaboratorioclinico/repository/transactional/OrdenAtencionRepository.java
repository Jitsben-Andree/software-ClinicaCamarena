package com.clinicacamarena.backendlaboratorioclinico.repository.transactional;
import com.clinicacamarena.backendlaboratorioclinico.model.transactional.OrdenAtencion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrdenAtencionRepository extends JpaRepository<OrdenAtencion, Integer> {
    // Método para contar cuántas órdenes hay hoy (útil para generar el código ORD-...)
    long count();
}
