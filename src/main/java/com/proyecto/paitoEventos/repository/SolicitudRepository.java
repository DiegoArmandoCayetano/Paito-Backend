package com.proyecto.paitoEventos.repository;

import com.proyecto.paitoEventos.entity.Solicitud;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository

public interface SolicitudRepository extends JpaRepository<Solicitud, Integer>{
    // Métodos automáticos para controlar el ciclo de vida de las solicitudes

    /**
 * Busca y devuelve una lista de todas las solicitudes cuya fecha de evento 
 * sea ANTERIOR (estrictamente antes) a la fecha que se le pase por parámetro.
 * 
 * Es una consulta automática de Spring Data JPA (Query Method).
 * 
 * Traducido a MySQL, Spring generará e internamente ejecutará:
 * SELECT * FROM solicitudes WHERE fecha_evento < ?;
 * 
 * @param fechaEvento La fecha límite para comparar (por ejemplo, LocalDate.now())
 * @return Un listado (List) con todas las solicitudes que cumplen la condición.
 */

    List<Solicitud> findByFechaEventoBefore(LocalDate fechaEvento);
}
