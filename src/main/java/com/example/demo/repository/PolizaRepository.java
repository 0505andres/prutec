package com.example.demo.repository;

import com.example.demo.model.Poliza;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;
import java.util.List;

public interface PolizaRepository extends JpaRepository<Poliza, Long> {
    Optional<Poliza> findByNumeroPoliza(String numeroPoliza);

    List<Poliza> findByTipoPoliza_Nombre(String nombre);

    List<Poliza> findByEstado(String estado);

    List<Poliza> findByTipoPoliza_NombreAndEstado(String nombre, String estado);

    @Query("SELECT p FROM Poliza p JOIN FETCH p.tipoPoliza tp")
    List<Poliza> listPolizas();
}
