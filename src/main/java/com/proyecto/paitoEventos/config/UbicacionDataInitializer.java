package com.proyecto.paitoEventos.config;

import com.proyecto.paitoEventos.entity.Departamento;
import com.proyecto.paitoEventos.entity.Municipio;
import com.proyecto.paitoEventos.entity.Pais;
import com.proyecto.paitoEventos.entity.TipoLocalidad;
import com.proyecto.paitoEventos.repository.DepartamentoRepository;
import com.proyecto.paitoEventos.repository.MunicipioRepository;
import com.proyecto.paitoEventos.repository.PaisRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;

/**
 * Inicializador idempotente del catálogo geográfico de Paíto Eventos.
 * Se ejecuta al arrancar la aplicación para poblar País -> Departamento -> Municipio
 * sin duplicar registros en reinicios ni saturar el pool de conexiones.
 */
@Configuration
@Order(1) // Se ejecuta primero si más adelante agregas otros CommandLineRunner (ej. admin inicial)
@RequiredArgsConstructor
public class UbicacionDataInitializer implements CommandLineRunner {

    private final PaisRepository paisRepository;
    private final DepartamentoRepository departamentoRepository;
    private final MunicipioRepository municipioRepository;

    @Override
    @Transactional // Mantiene las consultas y altas dentro de una sola transacción
    public void run(String... args) {
        // 1. País base (buscado por código ISO para evitar duplicados)
        Pais colombia = paisRepository.findByCodigoIso("COL")
                .orElseGet(() -> {
                    Pais pais = new Pais();
                    pais.setNombre("Colombia");
                    pais.setCodigoIso("COL");
                    return paisRepository.save(pais);
                });

        // 2. Departamento base asociado a Colombia
        Departamento norteSantander = departamentoRepository
                .findByPaisIdPaisAndNombreIgnoreCase(colombia.getIdPais(), "Norte de Santander")
                .orElseGet(() -> {
                    Departamento departamento = new Departamento();
                    departamento.setNombre("Norte de Santander");
                    departamento.setPais(colombia);
                    return departamentoRepository.save(departamento);
                });

        // 3. Catálogo inicial de ciudades y municipios para los selects en cascada
        Map<String, TipoLocalidad> localidades = Map.ofEntries(
                Map.entry("Cúcuta", TipoLocalidad.CIUDAD),
                Map.entry("El Zulia", TipoLocalidad.MUNICIPIO),
                Map.entry("Los Patios", TipoLocalidad.MUNICIPIO),
                Map.entry("Villa del Rosario", TipoLocalidad.MUNICIPIO),
                Map.entry("San Cayetano", TipoLocalidad.MUNICIPIO),
                Map.entry("Puerto Santander", TipoLocalidad.MUNICIPIO),
                Map.entry("Ocaña", TipoLocalidad.CIUDAD),
                Map.entry("Pamplona", TipoLocalidad.CIUDAD)
        );

        // Inserción idempotente: solo crea si aún no existe en Norte de Santander
        localidades.forEach((nombre, tipo) -> {
            if (!municipioRepository.existsByDepartamentoIdDepartamentoAndNombreIgnoreCase(
                    norteSantander.getIdDepartamento(), nombre)) {
                Municipio municipio = new Municipio();
                municipio.setNombre(nombre);
                municipio.setTipo(tipo);
                municipio.setDepartamento(norteSantander);
                municipioRepository.save(municipio);
            }
        });
    }
}
