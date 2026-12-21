package com.example.hum_incidencias.dto;

public class CerrarIncidenciaRequest {

    private Integer idCategoria;
    private String solucionDetalle;

    public CerrarIncidenciaRequest() {
    }

    public Integer getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(Integer idCategoria) {
        this.idCategoria = idCategoria;
    }

    public String getSolucionDetalle() {
        return solucionDetalle;
    }

    public void setSolucionDetalle(String solucionDetalle) {
        this.solucionDetalle = solucionDetalle;
    }
}