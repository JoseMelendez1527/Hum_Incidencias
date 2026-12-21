package com.example.hum_incidencias.model;

import jakarta.persistence.*;

@Entity
@Table(name = "salones")
public class Salon {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_salon")
    private Integer idSalon;

    @Column(nullable = false, unique = true, length = 15)
    private String codigo;

    @Column(length = 50)
    private String pabellon;

    @Column(name = "letra_zona", length = 1)
    private String letraZona;

    @Column(name = "tecnico_defecto", length = 100)
    private String tecnicoDefecto;

    public Salon() {
    }

    public Integer getIdSalon() {
        return idSalon;
    }

    public void setIdSalon(Integer idSalon) {
        this.idSalon = idSalon;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getPabellon() {
        return pabellon;
    }

    public void setPabellon(String pabellon) {
        this.pabellon = pabellon;
    }

    public String getLetraZona() {
        return letraZona;
    }

    public void setLetraZona(String letraZona) {
        this.letraZona = letraZona;
    }

    public String getTecnicoDefecto() {
        return tecnicoDefecto;
    }

    public void setTecnicoDefecto(String tecnicoDefecto) {
        this.tecnicoDefecto = tecnicoDefecto;
    }
}