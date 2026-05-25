package com.example.demo.mapper;

import com.example.demo.dto.RiesgoDTO;
import com.example.demo.model.Riesgo;

public class RiesgoMapper {
    public static RiesgoDTO toDto(Riesgo r) {
        if (r == null)
            return null;
        RiesgoDTO dto = new RiesgoDTO();
        dto.setId(r.getId());
        dto.setNombre(r.getNombre());
        dto.setDescripcion(r.getDescripcion());
        dto.setEstado(r.getEstado());
        return dto;
    }

    public static Riesgo toEntity(RiesgoDTO dto, Riesgo target) {
        if (dto == null)
            return null;
        Riesgo r = (target == null) ? new Riesgo() : target;
        r.setNombre(dto.getNombre());
        r.setDescripcion(dto.getDescripcion());
        r.setEstado(dto.getEstado());
        return r;
    }
}
