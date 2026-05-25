package com.example.demo.dto;

public class PolizaFiltroRequest {
    private String tipo; // nombre del tipo de poliza, e.g., COLECTIVA or INDIVIDUAL
    private String estado;

    public PolizaFiltroRequest() {
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
