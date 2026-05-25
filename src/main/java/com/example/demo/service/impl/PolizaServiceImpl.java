package com.example.demo.service.impl;

import com.example.demo.dto.*;
import com.example.demo.exception.BusinessException;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.mapper.PolizaMapper;
import com.example.demo.model.Poliza;
import com.example.demo.model.PolizaRiesgo;
import com.example.demo.model.Riesgo;
import com.example.demo.model.TipoPoliza;
import com.example.demo.repository.PolizaRiesgoRepository;
import com.example.demo.repository.PolizaRepository;
import com.example.demo.repository.RiesgoRepository;
import com.example.demo.repository.TipoPolizaRepository;
import com.example.demo.service.PolizaService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.Random;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class PolizaServiceImpl implements PolizaService {

    private final PolizaRepository polizaRepository;
    private final TipoPolizaRepository tipoPolizaRepository;
    private final PolizaRiesgoRepository polizaRiesgoRepository;
    private final RiesgoRepository riesgoRepository;

    @Value("${app.value.ipc:0.05}")
    private float globalIpc;

    public PolizaServiceImpl(PolizaRepository polizaRepository,
            TipoPolizaRepository tipoPolizaRepository,
            PolizaRiesgoRepository polizaRiesgoRepository,
            RiesgoRepository riesgoRepository) {
        this.polizaRepository = polizaRepository;
        this.tipoPolizaRepository = tipoPolizaRepository;
        this.polizaRiesgoRepository = polizaRiesgoRepository;
        this.riesgoRepository = riesgoRepository;
    }

    @Override
    public List<com.example.demo.dto.PolizaTipoEstadoResponse> findAll() {
        List<Poliza> list = polizaRepository.listPolizas();
        return list.stream().map(PolizaMapper::toTipoEstadoResponse).collect(Collectors.toList());
    }

    @Override
    public Poliza create(PolizaCreate pc) {
        Random random = new Random();
        int numeroAleatorio = random.nextInt(100);
        LocalDateTime ahora = LocalDateTime.now();
        DateTimeFormatter formateador = DateTimeFormatter.ofPattern("yyyyMMddHHmmss");
        String fechaFormateada = ahora.format(formateador);
        Poliza p = PolizaMapper.toEntity(pc, null);
        // Mostrar resultados
        TipoPoliza tipoPoliza = tipoPolizaRepository.findById(pc.getTipoPolizaId())
                .orElseThrow(() -> new ResourceNotFoundException("TipoPoliza not found: " + pc.getTipoPolizaId()));

        p.setNumeroPoliza(fechaFormateada + numeroAleatorio);
        p.setEstado("ACTIVA");
        p.setIpc(globalIpc);
        p.setTipoPoliza(tipoPoliza);
        return polizaRepository.save(p);
    }

    @Override
    public List<RiesgoResponse> getRiesgosByPoliza(Long polizaId) {
        Poliza poliza = polizaRepository.findById(polizaId)
                .orElseThrow(() -> new ResourceNotFoundException("Poliza not found: " + polizaId));
        List<PolizaRiesgo> list = polizaRiesgoRepository.findByPoliza(poliza);
        return list.stream().map(pr -> {
            Riesgo r = pr.getRiesgo();
            RiesgoResponse rr = new RiesgoResponse();
            rr.setId(r.getId());
            rr.setNombre(r.getNombre());
            rr.setDescripcion(r.getDescripcion());
            return rr;
        }).collect(Collectors.toList());
    }

    @Override
    @Transactional
    public PolizaResponse renovar(Long polizaId) {
        Poliza p = polizaRepository.findById(polizaId)
                .orElseThrow(() -> new ResourceNotFoundException("Poliza not found: " + polizaId));
        if ("CANCELADA".equalsIgnoreCase(p.getEstado())) {
            throw new BusinessException("No se puede renovar una póliza cancelada");
        }

        Poliza nuevap = new Poliza();
        double valorIPC = p.getValorCanon() * globalIpc;
        nuevap.setNumeroPoliza(p.getNumeroPoliza());
        nuevap.setEstado("ACTIVA");
        nuevap.setIpc(globalIpc);
        nuevap.setTipoPoliza(p.getTipoPoliza());
        nuevap.setValorCanon(p.getValorCanon() + valorIPC);

        LocalDate fechaInicio = p.getFechaInicio();
        LocalDate fechaFin = p.getFechaFinalizacion();
        long meses = ChronoUnit.MONTHS.between(fechaInicio, fechaFin);
        LocalDate fechaActual = LocalDate.now();

        nuevap.setValorPrima(nuevap.getValorCanon() * meses);
        nuevap.setFechaInicio(fechaActual);
        nuevap.setFechaFinalizacion(fechaActual.plusMonths((int) meses));
        nuevap.setAutorenueva(p.isAutorenueva());
        nuevap.setNumDocTomador(p.getNumDocTomador());
        nuevap.setNumDocBeneficiario(p.getNumDocBeneficiario());

        // p.setValorCanon(p.getValorCanon() * (1 + ipc));
        // p.setValorPrima(p.getValorPrima() * (1 + ipc));
        p.setEstado("RENOVADA");
        polizaRepository.save(p);
        Poliza savedNueva = polizaRepository.save(nuevap);
        List<PolizaRiesgo> riesgos = polizaRiesgoRepository.findByPoliza(p);
        for (PolizaRiesgo pr : riesgos) {
            PolizaRiesgo prn = new PolizaRiesgo();
            prn.setPoliza(nuevap);
            prn.setRiesgo(pr.getRiesgo());
            prn.setEstado(true);
            polizaRiesgoRepository.save(prn);
        }

        return PolizaMapper.toResponse(savedNueva);
    }

    @Override
    @Transactional
    public void cancelar(Long polizaId) {
        Poliza p = polizaRepository.findById(polizaId)
                .orElseThrow(() -> new ResourceNotFoundException("Poliza not found: " + polizaId));
        if (!"ACTIVA".equalsIgnoreCase(p.getEstado())) {
            throw new BusinessException("La póliza debe estar ACTIVA para ser cancelada.");
        }
        p.setEstado("CANCELADA");
        polizaRepository.save(p);
        List<PolizaRiesgo> riesgos = polizaRiesgoRepository.findByPoliza(p);
        for (PolizaRiesgo pr : riesgos) {
            pr.setEstado(false);
        }
        polizaRiesgoRepository.saveAll(riesgos);
    }

    @Override
    @Transactional
    public RiesgoResponse agregarRiesgo(Long polizaId, RiesgoRequest request) {
        Poliza p = polizaRepository.findById(polizaId)
                .orElseThrow(() -> new ResourceNotFoundException("Poliza not found: " + polizaId));
        String tipo = p.getTipoPoliza() != null ? p.getTipoPoliza().getNombre() : null;
        long count = polizaRiesgoRepository.countByPoliza(p);
        if ("INDIVIDUAL".equalsIgnoreCase(tipo) && count >= 1) {
            throw new BusinessException("No se puede agregar más riesgos a una póliza INDIVIDUAL");
        }

        Riesgo riesgo = riesgoRepository.findByNombreIgnoreCase(request.getNombre())
                .orElseGet(() -> {
                    Riesgo r = new Riesgo();
                    r.setNombre(request.getNombre());
                    r.setDescripcion(request.getDescripcion());
                    r.setEstado("ACTIVO");
                    return riesgoRepository.save(r);
                });

        PolizaRiesgo pr = polizaRiesgoRepository.findByPolizaAndRiesgo(p, riesgo)
                .orElseGet(() -> {
                    PolizaRiesgo nuevoPr = new PolizaRiesgo();
                    nuevoPr.setPoliza(p);
                    nuevoPr.setRiesgo(riesgo);
                    nuevoPr.setEstado(true);
                    return polizaRiesgoRepository.save(nuevoPr);
                });

        pr.setEstado(true);
        polizaRiesgoRepository.save(pr);

        RiesgoResponse rr = new RiesgoResponse();
        rr.setId(pr.getRiesgo().getId());
        rr.setNombre(pr.getRiesgo().getNombre());
        rr.setDescripcion(pr.getRiesgo().getDescripcion());
        return rr;

    }
}
