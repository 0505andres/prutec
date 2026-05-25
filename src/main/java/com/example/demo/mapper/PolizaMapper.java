package com.example.demo.mapper;

import com.example.demo.dto.PolizaCreate;
import com.example.demo.dto.PolizaDTO;
import com.example.demo.dto.PolizaResponse;
import com.example.demo.model.Poliza;
import com.example.demo.dto.PolizaTipoEstadoResponse;

import java.util.Objects;

public class PolizaMapper {
    public static PolizaDTO toDto(Poliza p) {
        if (p == null)
            return null;
        PolizaDTO dto = new PolizaDTO();
        dto.setId(p.getId());
        dto.setNumeroPoliza(p.getNumeroPoliza());
        dto.setNumDocTomador(p.getNumDocTomador());
        dto.setNumDocBeneficiario(p.getNumDocBeneficiario());
        dto.setFechaInicio(p.getFechaInicio());
        dto.setFechaFinalizacion(p.getFechaFinalizacion());
        dto.setAutorenueva(p.isAutorenueva());
        dto.setValorCanon(p.getValorCanon());
        dto.setValorPrima(p.getValorPrima());
        dto.setTipoPolizaId(p.getTipoPoliza() != null ? p.getTipoPoliza().getId() : null);
        return dto;
    }

    public static Poliza toEntity(PolizaDTO dto, Poliza target) {
        if (dto == null)
            return null;
        Poliza p = (target == null) ? new Poliza() : target;
        p.setNumeroPoliza(dto.getNumeroPoliza());
        p.setNumDocTomador(dto.getNumDocTomador());
        p.setNumDocBeneficiario(dto.getNumDocBeneficiario());
        p.setFechaInicio(dto.getFechaInicio());
        p.setFechaFinalizacion(dto.getFechaFinalizacion());
        p.setAutorenueva(dto.isAutorenueva());
        p.setValorCanon(dto.getValorCanon());
        p.setValorPrima(dto.getValorPrima());
        // tipoPoliza must be set by caller if needed (only id available in DTO)
        return p;
    }

    public static Poliza toEntity(PolizaCreate dto, Poliza target) {
        if (dto == null)
            return null;
        Poliza p = (target == null) ? new Poliza() : target;
        p.setNumDocTomador(dto.getNumDocTomador());
        p.setNumDocBeneficiario(dto.getNumDocBeneficiario());
        p.setFechaInicio(dto.getFechaInicio());
        p.setFechaFinalizacion(dto.getFechaFinalizacion());
        p.setAutorenueva(dto.isAutorenueva());
        p.setValorCanon(dto.getValorCanon());
        p.setValorPrima(dto.getValorPrima());
        // tipoPoliza must be set by caller if needed (only id available in DTO)
        return p;
    }

    public static PolizaResponse toResponse(Poliza p) {
        if (p == null)
            return null;
        PolizaResponse r = new PolizaResponse();
        r.setId(p.getId());
        r.setNumeroPoliza(p.getNumeroPoliza());
        r.setNumDocTomador(p.getNumDocTomador());
        r.setNumDocBeneficiario(p.getNumDocBeneficiario());
        r.setFechaInicio(p.getFechaInicio());
        r.setFechaFinalizacion(p.getFechaFinalizacion());
        r.setAutorenueva(p.isAutorenueva());
        r.setValorCanon(p.getValorCanon());
        r.setValorPrima(p.getValorPrima());
        r.setTipoPoliza(p.getTipoPoliza() != null ? p.getTipoPoliza().getNombre() : null);
        r.setEstado(p.getEstado());
        return r;
    }

    public static PolizaTipoEstadoResponse toTipoEstadoResponse(Poliza p) {
        if (p == null)
            return null;
        PolizaTipoEstadoResponse r = new PolizaTipoEstadoResponse();
        r.setTipoPoliza(p.getTipoPoliza() != null ? p.getTipoPoliza().getNombre() : null);
        r.setEstado(p.getEstado());
        return r;
    }
}
