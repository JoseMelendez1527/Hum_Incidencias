package com.example.hum_incidencias.repository;

import com.example.hum_incidencias.model.Incidencia;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface IncidenciaRepository extends JpaRepository<Incidencia, Long> {
    List<Incidencia> findByEstadoInOrderByFechaReporteDesc(List<String> estados);
    List<Incidencia> findAllByOrderByFechaReporteDesc();
}