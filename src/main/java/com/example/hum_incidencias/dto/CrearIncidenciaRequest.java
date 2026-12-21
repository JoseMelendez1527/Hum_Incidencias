package com.example.hum_incidencias.dto;

public class CrearIncidenciaRequest {

    private String codigoTicket;
    private String origen; // WSP o LLAMADA
    private String codigoSalon; // ej. A22
    private Integer idCategoria; // opcional al reportar
    private String descripcionInicial;

    public CrearIncidenciaRequest() {
    }

    public String getCodigoTicket() {
        return codigoTicket;
    }

    public void setCodigoTicket(String codigoTicket) {
        this.codigoTicket = codigoTicket;
    }

    public String getOrigen() {
        return origen;
    }

    public void setOrigen(String origen) {
        this.origen = origen;
    }

    public String getCodigoSalon() {
        return codigoSalon;
    }

    public void setCodigoSalon(String codigoSalon) {
        this.codigoSalon = codigoSalon;
    }

    public Integer getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(Integer idCategoria) {
        this.idCategoria = idCategoria;
    }

    public String getDescripcionInicial() {
        return descripcionInicial;
    }

    public void setDescripcionInicial(String descripcionInicial) {
        this.descripcionInicial = descripcionInicial;
    }
}