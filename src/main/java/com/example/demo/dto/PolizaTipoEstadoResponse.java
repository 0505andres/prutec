package com.example.demo.dto;

public class PolizaTipoEstadoResponse {
    private String tipoPoliza;
    private String estado;

    public PolizaTipoEstadoResponse() {
    }

    public String getTipoPoliza() {
        return tipoPoliza;
    }

    public void setTipoPoliza(String tipoPoliza) {
        this.tipoPoliza = tipoPoliza;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
