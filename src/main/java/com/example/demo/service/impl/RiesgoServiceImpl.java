package com.example.demo.service.impl;

import com.example.demo.dto.RiesgoDTO;
import com.example.demo.mapper.RiesgoMapper;
import com.example.demo.model.Riesgo;
import com.example.demo.repository.RiesgoRepository;
import com.example.demo.service.RiesgoService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RiesgoServiceImpl implements RiesgoService {
    private final RiesgoRepository repository;

    public RiesgoServiceImpl(RiesgoRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Riesgo> findAll() {
        return repository.findAll();
    }

    @Override
    public RiesgoDTO update(Long id, Riesgo r) {
        repository.findById(id).map(existing -> {
            existing.setNombre(r.getNombre());
            existing.setDescripcion(r.getDescripcion());
            existing.setEstado(r.getEstado());
            return repository.save(existing);
        }).orElseThrow(() -> new IllegalArgumentException("Riesgo no encontrado"));

        return RiesgoMapper.toDto(r);
    }

}
