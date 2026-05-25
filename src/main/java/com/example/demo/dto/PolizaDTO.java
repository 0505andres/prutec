package com.example.demo.dto;

import java.time.LocalDate;

public class PolizaDTO {
    private Long id;
    private String numeroPoliza;
    private String numDocTomador;
    private String numDocBeneficiario;
    private LocalDate fechaInicio;
    private LocalDate fechaFinalizacion;
    private boolean autorenueva;
    private double valorCanon;
    private double valorPrima;
    private Long tipoPolizaId;
    private String estado;
    private float ipc;

    public PolizaDTO() {
    }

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

    public Long getTipoPolizaId() {
        return tipoPolizaId;
    }

    public void setTipoPolizaId(Long tipoPolizaId) {
        this.tipoPolizaId = tipoPolizaId;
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
