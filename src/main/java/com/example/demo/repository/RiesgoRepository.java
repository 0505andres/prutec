package com.example.demo.repository;

import com.example.demo.model.Riesgo;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface RiesgoRepository extends JpaRepository<Riesgo, Long> {

    Optional<Riesgo> findByNombreIgnoreCase(String nombre);
}
