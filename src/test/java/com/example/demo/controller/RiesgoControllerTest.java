package com.example.demo.controller;

import com.example.demo.dto.RiesgoDTO;
import com.example.demo.model.Riesgo;
import com.example.demo.service.RiesgoService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(RiesgoController.class)
public class RiesgoControllerTest {

    @Autowired
    private MockMvc mvc;

    @MockBean
    private RiesgoService service;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void cancelar_shouldReturnUpdatedRiesgoDTO() throws Exception {
        Riesgo r = new Riesgo();
        r.setNombre("R-1");
        r.setDescripcion("d");
        r.setEstado("ACT");

        RiesgoDTO dto = new RiesgoDTO();
        dto.setId(9L);
        dto.setNombre("R-1");
        dto.setDescripcion("d");
        dto.setEstado("CANCELLED");

        given(service.update(any(Long.class), any(Riesgo.class))).willReturn(dto);

        mvc.perform(post("/riesgos/9/cancelar")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(r)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(9))
                .andExpect(jsonPath("$.estado").value("CANCELLED"));
    }

}
