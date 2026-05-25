package com.example.demo.controller;

import com.example.demo.dto.*;
import com.example.demo.model.Poliza;
import com.example.demo.service.PolizaService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.Collections;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.doNothing;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(PolizaController.class)
public class PolizaControllerTest {

    @Autowired
    private MockMvc mvc;

    @MockBean
    private PolizaService service;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void list_shouldReturnList() throws Exception {
        PolizaTipoEstadoResponse r = new PolizaTipoEstadoResponse();
        r.setTipoPoliza("Auto");
        r.setEstado("Vigente");
        given(service.findAll()).willReturn(Collections.singletonList(r));

        mvc.perform(get("/polizas").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].tipoPoliza").value("Auto"));
    }

    @Test
    void getRiesgos_shouldReturnRiesgos() throws Exception {
        RiesgoResponse rr = new RiesgoResponse();
        rr.setId(1L);
        rr.setNombre("R1");
        rr.setDescripcion("desc");
        rr.setEstado("ACT");
        given(service.getRiesgosByPoliza(1L)).willReturn(Collections.singletonList(rr));

        mvc.perform(get("/polizas/1/riesgos").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].nombre").value("R1"));
    }

    @Test
    void renovar_shouldReturnPolizaResponse() throws Exception {
        PolizaResponse pr = new PolizaResponse();
        pr.setId(10L);
        pr.setNumeroPoliza("P-100");
        given(service.renovar(1L)).willReturn(pr);

        mvc.perform(post("/polizas/1/renovar").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(10));
    }

    @Test
    void cancelar_shouldReturnNoContent() throws Exception {
        doNothing().when(service).cancelar(1L);

        mvc.perform(post("/polizas/1/cancelar").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isNoContent());
    }

    @Test
    void agregarRiesgo_shouldAddAndReturnList() throws Exception {
        RiesgoRequest req = new RiesgoRequest();
        req.setNombre("R-New");
        req.setDescripcion("d");

        RiesgoResponse added = new RiesgoResponse();
        added.setId(5L);
        added.setNombre("R-New");
        given(service.agregarRiesgo(eq(1L), any(RiesgoRequest.class))).willReturn(added);
        given(service.getRiesgosByPoliza(1L)).willReturn(Collections.singletonList(added));

        mvc.perform(post("/polizas/1/riesgos")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(5));
    }

    @Test
    void create_shouldReturnCreatedPoliza() throws Exception {
        PolizaCreate pc = new PolizaCreate();
        pc.setNumDocTomador("T001");
        pc.setNumDocBeneficiario("B001");
        pc.setFechaInicio(LocalDate.now());
        pc.setFechaFinalizacion(LocalDate.now().plusDays(365));

        Poliza created = new Poliza();
        created.setId(42L);
        created.setNumeroPoliza("N-42");
        given(service.create(any(PolizaCreate.class))).willReturn(created);

        mvc.perform(post("/polizas")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(pc)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(42));
    }

}
