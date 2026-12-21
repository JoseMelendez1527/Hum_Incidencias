package com.example.hum_incidencias.service;

import com.example.hum_incidencias.dto.CerrarIncidenciaRequest;
import com.example.hum_incidencias.dto.CrearIncidenciaRequest;
import com.example.hum_incidencias.dto.TomarIncidenciaRequest;
import com.example.hum_incidencias.model.CategoriaFalla;
import com.example.hum_incidencias.model.Incidencia;
import com.example.hum_incidencias.model.Salon;
import com.example.hum_incidencias.model.Tecnico;
import com.example.hum_incidencias.repository.CategoriaFallaRepository;
import com.example.hum_incidencias.repository.IncidenciaRepository;
import com.example.hum_incidencias.repository.SalonRepository;
import com.example.hum_incidencias.repository.TecnicoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class IncidenciaService {

    private final IncidenciaRepository incidenciaRepository;
    private final SalonRepository salonRepository;
    private final TecnicoRepository tecnicoRepository;
    private final CategoriaFallaRepository categoriaFallaRepository;

    public IncidenciaService(
            IncidenciaRepository incidenciaRepository,
            SalonRepository salonRepository,
            TecnicoRepository tecnicoRepository,
            CategoriaFallaRepository categoriaFallaRepository
    ) {
        this.incidenciaRepository = incidenciaRepository;
        this.salonRepository = salonRepository;
        this.tecnicoRepository = tecnicoRepository;
        this.categoriaFallaRepository = categoriaFallaRepository;
    }

    public List<Incidencia> listarActivas() {
        return incidenciaRepository.findByEstadoInOrderByFechaReporteDesc(
                List.of("REPORTADO", "EN_CAMINO")
        );
    }

    public List<Incidencia> listarTodas() {
        return incidenciaRepository.findAllByOrderByFechaReporteDesc();
    }

    @Transactional
    public Incidencia crearIncidencia(CrearIncidenciaRequest request) {
        Salon salon = salonRepository.findByCodigo(request.getCodigoSalon())
                .orElseThrow(() -> new IllegalArgumentException("Salón no encontrado: " + request.getCodigoSalon()));

        Incidencia incidencia = new Incidencia();
        incidencia.setCodigoTicket(request.getCodigoTicket());
        incidencia.setOrigen(request.getOrigen());
        incidencia.setSalon(salon);
        incidencia.setDescripcionInicial(request.getDescripcionInicial());
        incidencia.setEstado("REPORTADO");
        incidencia.setFechaReporte(LocalDateTime.now());
        incidencia.setTecnicoDefecto(salon.getTecnicoDefecto());

        if (request.getIdCategoria() != null) {
            CategoriaFalla categoria = categoriaFallaRepository.findById(request.getIdCategoria())
                    .orElseThrow(() -> new IllegalArgumentException("Categoría no encontrada: " + request.getIdCategoria()));
            incidencia.setCategoria(categoria);
        }

        return incidenciaRepository.save(incidencia);
    }

    @Transactional
    public Incidencia tomarIncidencia(Long idIncidencia, TomarIncidenciaRequest request) {
        Incidencia incidencia = incidenciaRepository.findById(idIncidencia)
                .orElseThrow(() -> new IllegalArgumentException("Incidencia no encontrada: " + idIncidencia));

        Tecnico tecnico = tecnicoRepository.findById(request.getIdTecnicoAtendio())
                .orElseThrow(() -> new IllegalArgumentException("Técnico no encontrado: " + request.getIdTecnicoAtendio()));

        incidencia.setTecnicoAtendio(tecnico);
        incidencia.setEstado("EN_CAMINO");
        if (incidencia.getFechaTomado() == null) {
            incidencia.setFechaTomado(LocalDateTime.now());
        }

        return incidenciaRepository.save(incidencia);
    }

    @Transactional
    public Incidencia cerrarIncidencia(Long idIncidencia, CerrarIncidenciaRequest request) {
        Incidencia incidencia = incidenciaRepository.findById(idIncidencia)
                .orElseThrow(() -> new IllegalArgumentException("Incidencia no encontrada: " + idIncidencia));

        if (request.getIdCategoria() != null) {
            CategoriaFalla categoria = categoriaFallaRepository.findById(request.getIdCategoria())
                    .orElseThrow(() -> new IllegalArgumentException("Categoría no encontrada: " + request.getIdCategoria()));
            incidencia.setCategoria(categoria);
        }

        LocalDateTime fechaCierre = LocalDateTime.now();
        incidencia.setSolucionDetalle(request.getSolucionDetalle());
        incidencia.setEstado("RESUELTO");
        incidencia.setFechaCierre(fechaCierre);

        LocalDateTime inicioCalculo = incidencia.getFechaTomado() != null
                ? incidencia.getFechaTomado()
                : incidencia.getFechaReporte();

        long minutos = Duration.between(inicioCalculo, fechaCierre).toMinutes();
        incidencia.setDuracionMinutos((int) Math.max(0, minutos));

        return incidenciaRepository.save(incidencia);
    }
}