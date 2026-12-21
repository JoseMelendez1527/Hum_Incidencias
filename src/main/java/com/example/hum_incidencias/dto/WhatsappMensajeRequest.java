package com.example.hum_incidencias.dto;

public class WhatsappMensajeRequest {

    private String telefonoRemitente;
    private String mensaje;

    public WhatsappMensajeRequest() {
    }

    public String getTelefonoRemitente() {
        return telefonoRemitente;
    }

    public void setTelefonoRemitente(String telefonoRemitente) {
        this.telefonoRemitente = telefonoRemitente;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }
}