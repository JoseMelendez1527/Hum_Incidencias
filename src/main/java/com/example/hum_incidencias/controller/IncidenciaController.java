package com.example.hum_incidencias.controller;

import com.example.hum_incidencias.dto.CerrarIncidenciaRequest;
import com.example.hum_incidencias.dto.CrearIncidenciaRequest;
import com.example.hum_incidencias.dto.TomarIncidenciaRequest;
import com.example.hum_incidencias.model.Incidencia;
import com.example.hum_incidencias.service.IncidenciaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/incidencias")
@CrossOrigin(origins = "*")
public class IncidenciaController {

    private final IncidenciaService incidenciaService;

    public IncidenciaController(IncidenciaService incidenciaService) {
        this.incidenciaService = incidenciaService;
    }

    @GetMapping("/activas")
    public ResponseEntity<List<Incidencia>> listarActivas() {
        return ResponseEntity.ok(incidenciaService.listarActivas());
    }

    @GetMapping
    public ResponseEntity<List<Incidencia>> listarTodas() {
        return ResponseEntity.ok(incidenciaService.listarTodas());
    }

    @PostMapping
    public ResponseEntity<Incidencia> crearIncidencia(@RequestBody CrearIncidenciaRequest request) {
        Incidencia creada = incidenciaService.crearIncidencia(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(creada);
    }

    @PatchMapping("/{id}/tomar")
    public ResponseEntity<Incidencia> tomarIncidencia(
            @PathVariable Long id,
            @RequestBody TomarIncidenciaRequest request
    ) {
        return ResponseEntity.ok(incidenciaService.tomarIncidencia(id, request));
    }

    @PatchMapping("/{id}/cerrar")
    public ResponseEntity<Incidencia> cerrarIncidencia(
            @PathVariable Long id,
            @RequestBody CerrarIncidenciaRequest request
    ) {
        return ResponseEntity.ok(incidenciaService.cerrarIncidencia(id, request));
    }
}