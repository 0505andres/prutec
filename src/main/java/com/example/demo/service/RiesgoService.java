package com.example.demo.service;

import com.example.demo.model.Riesgo;
import com.example.demo.dto.RiesgoDTO;
import java.util.List;

public interface RiesgoService {
    List<Riesgo> findAll();

    RiesgoDTO update(Long id, Riesgo r);

}
