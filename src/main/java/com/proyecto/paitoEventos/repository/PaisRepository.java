package com.proyecto.paitoEventos.repository;

import com.proyecto.paitoEventos.entity.Pais;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface PaisRepository extends JpaRepository<Pais, Integer> {
    Optional<Pais> findByCodigoIso(String codigoIso);
}
