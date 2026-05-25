package com.example.demo.controller;

import com.example.demo.model.Riesgo;
import com.example.demo.dto.RiesgoDTO;
import com.example.demo.service.RiesgoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/riesgos")
public class RiesgoController {
    private final RiesgoService service;

    public RiesgoController(RiesgoService service) {
        this.service = service;
    }

    @PostMapping("/{id}/cancelar")
    public ResponseEntity<RiesgoDTO> cancelar(@PathVariable Long id, @RequestBody Riesgo r) {
        return ResponseEntity.ok(service.update(id, r));
    }

}
