package com.example.demo.repository;

import com.example.demo.model.Poliza;
import com.example.demo.model.PolizaRiesgo;
import com.example.demo.model.Riesgo;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PolizaRiesgoRepository extends JpaRepository<PolizaRiesgo, Long> {
    List<PolizaRiesgo> findByPoliza(Poliza poliza);

    long countByPoliza(Poliza poliza);

    Optional<PolizaRiesgo> findByPolizaAndRiesgo(Poliza poliza, Riesgo riesgo);
}
