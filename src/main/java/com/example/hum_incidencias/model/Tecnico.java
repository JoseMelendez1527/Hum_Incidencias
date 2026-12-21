package com.example.hum_incidencias.model;

import jakarta.persistence.*;

@Entity
@Table(name = "tecnicos")
public class Tecnico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_tecnico")
    private Integer idTecnico;

    @Column(nullable = false, length = 100)
    private String nombre;

    @Column(name = "telefono_wsp", length = 25)
    private String telefonoWsp;

    @Column(nullable = false)
    private Boolean activo = true;

    public Tecnico() {
    }

    public Integer getIdTecnico() {
        return idTecnico;
    }

    public void setIdTecnico(Integer idTecnico) {
        this.idTecnico = idTecnico;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTelefonoWsp() {
        return telefonoWsp;
    }

    public void setTelefonoWsp(String telefonoWsp) {
        this.telefonoWsp = telefonoWsp;
    }

    public Boolean getActivo() {
        return activo;
    }

    public void setActivo(Boolean activo) {
        this.activo = activo;
    }
}