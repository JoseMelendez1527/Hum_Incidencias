package com.example.hum_incidencias.repository;

import com.example.hum_incidencias.model.Tecnico;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TecnicoRepository extends JpaRepository<Tecnico, Integer> {
    List<Tecnico> findByActivoTrue();
}