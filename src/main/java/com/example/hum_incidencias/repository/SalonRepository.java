package com.example.hum_incidencias.repository;

import com.example.hum_incidencias.model.Salon;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface SalonRepository extends JpaRepository<Salon, Integer> {
    Optional<Salon> findByCodigo(String codigo);
}