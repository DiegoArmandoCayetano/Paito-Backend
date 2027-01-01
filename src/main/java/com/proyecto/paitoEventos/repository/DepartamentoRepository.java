package com.proyecto.paitoEventos.repository;

import com.proyecto.paitoEventos.entity.Departamento;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface DepartamentoRepository extends JpaRepository<Departamento, Integer> {
    Optional<Departamento> findByPaisIdPaisAndNombreIgnoreCase(Integer idPais, String nombre);
    List<Departamento> findByPaisIdPaisOrderByNombreAsc(Integer idPais);
}
