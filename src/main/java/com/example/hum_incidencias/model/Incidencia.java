package com.example.hum_incidencias.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "incidencias")
public class Incidencia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_incidencia")
    private Long idIncidencia;

    @Column(name = "codigo_ticket", nullable = false, unique = true, length = 20)
    private String codigoTicket;

    @Column(nullable = false, length = 15)
    private String origen;

    @ManyToOne(optional = false)
    @JoinColumn(name = "id_salon", nullable = false)
    private Salon salon;

    @ManyToOne
    @JoinColumn(name = "id_categoria")
    private CategoriaFalla categoria;

    @Column(name = "descripcion_inicial", nullable = false, length = 255)
    private String descripcionInicial;

    @Column(name = "solucion_detalle", columnDefinition = "TEXT")
    private String solucionDetalle;

    @Column(nullable = false, length = 20)
    private String estado = "REPORTADO";

    @Column(name = "fecha_reporte", nullable = false)
    private LocalDateTime fechaReporte;

    @Column(name = "fecha_tomado")
    private LocalDateTime fechaTomado;

    @Column(name = "fecha_cierre")
    private LocalDateTime fechaCierre;

    @Column(name = "duracion_minutos")
    private Integer duracionMinutos;

    @Column(name = "tecnico_defecto", length = 100)
    private String tecnicoDefecto;

    @ManyToOne
    @JoinColumn(name = "id_tecnico_atendio")
    private Tecnico tecnicoAtendio;

    public Incidencia() {
    }

    public Long getIdIncidencia() {
        return idIncidencia;
    }

    public void setIdIncidencia(Long idIncidencia) {
        this.idIncidencia = idIncidencia;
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

    public Salon getSalon() {
        return salon;
    }

    public void setSalon(Salon salon) {
        this.salon = salon;
    }

    public CategoriaFalla getCategoria() {
        return categoria;
    }

    public void setCategoria(CategoriaFalla categoria) {
        this.categoria = categoria;
    }

    public String getDescripcionInicial() {
        return descripcionInicial;
    }

    public void setDescripcionInicial(String descripcionInicial) {
        this.descripcionInicial = descripcionInicial;
    }

    public String getSolucionDetalle() {
        return solucionDetalle;
    }

    public void setSolucionDetalle(String solucionDetalle) {
        this.solucionDetalle = solucionDetalle;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public LocalDateTime getFechaReporte() {
        return fechaReporte;
    }

    public void setFechaReporte(LocalDateTime fechaReporte) {
        this.fechaReporte = fechaReporte;
    }

    public LocalDateTime getFechaTomado() {
        return fechaTomado;
    }

    public void setFechaTomado(LocalDateTime fechaTomado) {
        this.fechaTomado = fechaTomado;
    }

    public LocalDateTime getFechaCierre() {
        return fechaCierre;
    }

    public void setFechaCierre(LocalDateTime fechaCierre) {
        this.fechaCierre = fechaCierre;
    }

    public Integer getDuracionMinutos() {
        return duracionMinutos;
    }

    public void setDuracionMinutos(Integer duracionMinutos) {
        this.duracionMinutos = duracionMinutos;
    }

    public String getTecnicoDefecto() {
        return tecnicoDefecto;
    }

    public void setTecnicoDefecto(String tecnicoDefecto) {
        this.tecnicoDefecto = tecnicoDefecto;
    }

    public Tecnico getTecnicoAtendio() {
        return tecnicoAtendio;
    }

    public void setTecnicoAtendio(Tecnico tecnicoAtendio) {
        this.tecnicoAtendio = tecnicoAtendio;
    }
}