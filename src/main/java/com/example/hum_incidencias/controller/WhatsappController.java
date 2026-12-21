package com.example.hum_incidencias.controller;

import com.example.hum_incidencias.dto.WhatsappMensajeRequest;
import com.example.hum_incidencias.model.Incidencia;
import com.example.hum_incidencias.service.WhatsappService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/whatsapp")
@CrossOrigin(origins = "*")
public class WhatsappController {

    private final WhatsappService whatsappService;

    public WhatsappController(WhatsappService whatsappService) {
        this.whatsappService = whatsappService;
    }

    @PostMapping(value = "/mensaje", produces = "application/json;charset=UTF-8")
    public ResponseEntity<Object> recibirMensaje(@RequestBody WhatsappMensajeRequest request) {
        Incidencia creada = whatsappService.procesarMensaje(request);
        String respuestaTexto = whatsappService.construirRespuestaTexto(creada);

        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of(
                "respuestaWhatsapp", respuestaTexto,
                "incidencia", creada
        ));
    }
}