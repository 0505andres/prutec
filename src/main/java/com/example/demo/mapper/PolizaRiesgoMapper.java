package com.example.demo.mapper;

import com.example.demo.dto.PolizaRiesgoDTO;
import com.example.demo.model.PolizaRiesgo;

public class PolizaRiesgoMapper {
    public static PolizaRiesgoDTO toDto(PolizaRiesgo pr) {
        if (pr == null)
            return null;
        PolizaRiesgoDTO dto = new PolizaRiesgoDTO();
        dto.setId(pr.getId());
        dto.setPolizaId(pr.getPoliza() != null ? pr.getPoliza().getId() : null);
        dto.setRiesgoId(pr.getRiesgo() != null ? pr.getRiesgo().getId() : null);
        dto.setEstado(pr.isEstado());
        return dto;
    }

    public static PolizaRiesgo toEntity(PolizaRiesgoDTO dto, PolizaRiesgo target) {
        if (dto == null)
            return null;
        PolizaRiesgo pr = (target == null) ? new PolizaRiesgo() : target;
        pr.setEstado(dto.isEstado());
        // Associations must be set by caller
        return pr;
    }
}
