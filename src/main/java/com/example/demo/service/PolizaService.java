package com.example.demo.service;

import com.example.demo.dto.*;
import com.example.demo.model.Poliza;

import java.util.List;
import java.util.Optional;

public interface PolizaService {
    List<com.example.demo.dto.PolizaTipoEstadoResponse> findAll();

    Poliza create(PolizaCreate p);

    List<RiesgoResponse> getRiesgosByPoliza(Long polizaId);

    PolizaResponse renovar(Long polizaId);

    void cancelar(Long polizaId);

    RiesgoResponse agregarRiesgo(Long polizaId, RiesgoRequest request);
}
