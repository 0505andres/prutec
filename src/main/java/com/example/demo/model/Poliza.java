package com.example.demo.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "polizas")
public class Poliza {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String numeroPoliza;

    @Column(nullable = false)
    private String numDocTomador;

    @Column(nullable = false)
    private String numDocBeneficiario;

    @Column(nullable = false, columnDefinition = "TEXT")
    @Convert(converter = com.example.demo.converter.LocalDateAttributeConverter.class)
    private LocalDate fechaInicio;

    @Column(nullable = false, columnDefinition = "TEXT")
    @Convert(converter = com.example.demo.converter.LocalDateAttributeConverter.class)
    private LocalDate fechaFinalizacion;

    @Column(nullable = false)
    private boolean autorenueva;

    @Column(nullable = false)
    private double valorCanon;

    @Column(nullable = false)
    private float ipc;

    @Column(nullable = true)
    private double valorPrima;

    @ManyToOne(optional = false)
    @JoinColumn(name = "tipo_poliza_id", nullable = false)
    private TipoPoliza tipoPoliza;

    @Column(nullable = false)
    private String estado;

    public Poliza() {
    }

    // getters and setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNumeroPoliza() {
        return numeroPoliza;
    }

    public void setNumeroPoliza(String numeroPoliza) {
        this.numeroPoliza = numeroPoliza;
    }

    public String getNumDocTomador() {
        return numDocTomador;
    }

    public void setNumDocTomador(String numDocTomador) {
        this.numDocTomador = numDocTomador;
    }

    public String getNumDocBeneficiario() {
        return numDocBeneficiario;
    }

    public void setNumDocBeneficiario(String numDocBeneficiario) {
        this.numDocBeneficiario = numDocBeneficiario;
    }

    public LocalDate getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(LocalDate fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public LocalDate getFechaFinalizacion() {
        return fechaFinalizacion;
    }

    public void setFechaFinalizacion(LocalDate fechaFinalizacion) {
        this.fechaFinalizacion = fechaFinalizacion;
    }

    public boolean isAutorenueva() {
        return autorenueva;
    }

    public void setAutorenueva(boolean autorenueva) {
        this.autorenueva = autorenueva;
    }

    public double getValorCanon() {
        return valorCanon;
    }

    public void setValorCanon(double valorCanon) {
        this.valorCanon = valorCanon;
    }

    public double getValorPrima() {
        return valorPrima;
    }

    public void setValorPrima(double valorPrima) {
        this.valorPrima = valorPrima;
    }

    public TipoPoliza getTipoPoliza() {
        return tipoPoliza;
    }

    public void setTipoPoliza(TipoPoliza tipoPoliza) {
        this.tipoPoliza = tipoPoliza;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public float getIpc() {
        return ipc;
    }

    public void setIpc(float ipc) {
        this.ipc = ipc;
    }

}
