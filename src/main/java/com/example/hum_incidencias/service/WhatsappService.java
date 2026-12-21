package com.example.hum_incidencias.service;

import com.example.hum_incidencias.dto.CrearIncidenciaRequest;
import com.example.hum_incidencias.dto.WhatsappMensajeRequest;
import com.example.hum_incidencias.model.CategoriaFalla;
import com.example.hum_incidencias.model.Incidencia;
import com.example.hum_incidencias.model.Salon;
import com.example.hum_incidencias.repository.CategoriaFallaRepository;
import com.example.hum_incidencias.repository.SalonRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
public class WhatsappService {

    private final IncidenciaService incidenciaService;
    private final SalonRepository salonRepository;
    private final CategoriaFallaRepository categoriaFallaRepository;

    public WhatsappService(
            IncidenciaService incidenciaService,
            SalonRepository salonRepository,
            CategoriaFallaRepository categoriaFallaRepository
    ) {
        this.incidenciaService = incidenciaService;
        this.salonRepository = salonRepository;
        this.categoriaFallaRepository = categoriaFallaRepository;
    }

    @Transactional
    public Incidencia procesarMensaje(WhatsappMensajeRequest request) {
        String texto = request != null && request.getMensaje() != null
                ? request.getMensaje().trim()
                : "";

        if (texto.isBlank()) {
            throw new IllegalArgumentException("El mensaje de WhatsApp no puede estar vac\u00edo.");
        }

        String codigoSalon = extraerCodigoSalon(texto);
        if (codigoSalon == null) {
            throw new IllegalArgumentException("No se encontr\u00f3 un c\u00f3digo de sal\u00f3n v\u00e1lido en el mensaje: " + texto);
        }

        Salon salon = salonRepository.findByCodigo(codigoSalon)
                .orElseThrow(() -> new IllegalArgumentException("Sal\u00f3n no encontrado: " + codigoSalon));

        Integer idCategoria = detectarCategoriaId(texto);
        String codigoTicket = "TKT-" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss"));

        String descripcion = request.getTelefonoRemitente() != null && !request.getTelefonoRemitente().isBlank()
                ? texto + " (WSP: " + request.getTelefonoRemitente().trim() + ")"
                : texto;

        CrearIncidenciaRequest crearReq = new CrearIncidenciaRequest();
        crearReq.setCodigoTicket(codigoTicket);
        crearReq.setOrigen("WSP");
        crearReq.setCodigoSalon(salon.getCodigo());
        crearReq.setIdCategoria(idCategoria);
        crearReq.setDescripcionInicial(descripcion);

        return incidenciaService.crearIncidencia(crearReq);
    }

    public String construirRespuestaTexto(Incidencia incidencia) {
        String categoriaNombre = incidencia.getCategoria() != null
                ? incidencia.getCategoria().getNombre()
                : "Sin clasificar";
        String tecnico = incidencia.getTecnicoDefecto() != null
                ? incidencia.getTecnicoDefecto()
                : "Soporte TI";

        return "Ticket " + incidencia.getCodigoTicket()
                + " registrado (" + incidencia.getEstado() + ")"
                + " | Sal\u00f3n: " + incidencia.getSalon().getCodigo()
                + " | Categor\u00eda: " + categoriaNombre
                + " | Asignado a: " + tecnico;
    }

    private String extraerCodigoSalon(String texto) {
        Matcher matcher = Pattern.compile("\\b([A-Za-z]{1,2}\\d{1,3})\\b").matcher(texto);
        if (matcher.find()) {
            return matcher.group(1).toUpperCase(Locale.ROOT);
        }
        return null;
    }

    private Integer detectarCategoriaId(String texto) {
        String minusculas = texto.toLowerCase(Locale.ROOT);
        List<CategoriaFalla> categorias = categoriaFallaRepository.findAll();
        for (CategoriaFalla cat : categorias) {
            if (cat.getNombre() != null && minusculas.contains(cat.getNombre().toLowerCase(Locale.ROOT))) {
                return cat.getIdCategoria();
            }
        }
        return null;
    }
}