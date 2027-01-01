package com.proyecto.paitoEventos.repository;

import com.proyecto.paitoEventos.entity.Municipio;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MunicipioRepository extends JpaRepository<Municipio, Integer> {
    boolean existsByDepartamentoIdDepartamentoAndNombreIgnoreCase(Integer idDepartamento, String nombre);
    List<Municipio> findByDepartamentoIdDepartamentoOrderByNombreAsc(Integer idDepartamento);
}
