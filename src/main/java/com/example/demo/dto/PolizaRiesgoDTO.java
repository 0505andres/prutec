package com.example.demo.dto;

public class PolizaRiesgoDTO {
    private Long id;
    private Long polizaId;
    private Long riesgoId;
    private boolean estado;

    public PolizaRiesgoDTO() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getPolizaId() {
        return polizaId;
    }

    public void setPolizaId(Long polizaId) {
        this.polizaId = polizaId;
    }

    public Long getRiesgoId() {
        return riesgoId;
    }

    public void setRiesgoId(Long riesgoId) {
        this.riesgoId = riesgoId;
    }

    public boolean isEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }
}
