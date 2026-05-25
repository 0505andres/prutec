package com.example.demo.controller;

import com.example.demo.dto.*;
import com.example.demo.model.Poliza;
import com.example.demo.service.PolizaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/polizas")
public class PolizaController {
    private final PolizaService service;

    public PolizaController(PolizaService service) {
        this.service = service;
    }

    @GetMapping
    public List<PolizaTipoEstadoResponse> list() {
        return service.findAll();
    }

    @GetMapping("/{id}/riesgos")
    public ResponseEntity<List<RiesgoResponse>> getRiesgos(@PathVariable Long id) {
        List<RiesgoResponse> list = service.getRiesgosByPoliza(id);
        return ResponseEntity.ok(list);
    }

    @PostMapping("/{id}/renovar")
    public ResponseEntity<PolizaResponse> renovar(@PathVariable Long id) {
        PolizaResponse resp = service.renovar(id);
        return ResponseEntity.ok(resp);
    }

    @PostMapping("/{id}/cancelar")
    public ResponseEntity<Void> cancelar(@PathVariable Long id) {
        service.cancelar(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{id}/riesgos")
    public ResponseEntity<List<RiesgoResponse>> agregarRiesgo(@PathVariable Long id, @RequestBody RiesgoRequest req) {
        RiesgoResponse rr = service.agregarRiesgo(id, req);
        List<RiesgoResponse> list = service.getRiesgosByPoliza(id);
        return ResponseEntity.ok(list);
    }

    @PostMapping
    public ResponseEntity<Poliza> create(@RequestBody PolizaCreate p) {
        Poliza created = service.create(p);
        return ResponseEntity.created(URI.create("/polizas/")).body(created);
    }

}
