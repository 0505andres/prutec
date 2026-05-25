package com.example.demo.model;

import jakarta.persistence.*;

@Entity
@Table(name = "polizas_riesgos")
public class PolizaRiesgo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "poliza_id", nullable = false)
    private Poliza poliza;

    @ManyToOne(optional = false)
    @JoinColumn(name = "riesgo_id", nullable = false)
    private Riesgo riesgo;

    @Column(nullable = false)
    private boolean estado;

    public PolizaRiesgo() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Poliza getPoliza() {
        return poliza;
    }

    public void setPoliza(Poliza poliza) {
        this.poliza = poliza;
    }

    public Riesgo getRiesgo() {
        return riesgo;
    }

    public void setRiesgo(Riesgo riesgo) {
        this.riesgo = riesgo;
    }

    public boolean isEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }

}
