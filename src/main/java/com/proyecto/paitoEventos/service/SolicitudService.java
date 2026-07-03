package com.proyecto.paitoEventos.service;

import com.proyecto.paitoEventos.entity.Cliente;
import com.proyecto.paitoEventos.entity.EstadoOferta;
import com.proyecto.paitoEventos.entity.EstadoSolicitud;
import com.proyecto.paitoEventos.entity.Oferta;
import com.proyecto.paitoEventos.entity.Solicitud;
import com.proyecto.paitoEventos.repository.ClienteRepository;
import com.proyecto.paitoEventos.repository.OfertaRepository;
import com.proyecto.paitoEventos.repository.SolicitudRepository;

import java.math.BigDecimal;
import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.config.RuntimeBeanNameReference;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service

public class SolicitudService {
    @Autowired
    private SolicitudRepository solicitudRepository;

    @Autowired
    private OfertaRepository ofertaRepository;

    @Autowired
    private ClienteRepository clienteRepository;


    // 1. El método ahora recibe los datos que necesitas (la solicitud a crear y el id del cliente)
    public Solicitud crearSolicitud(Solicitud solicitud, Integer idCliente){
        
        // 1. El método ahora recibe los datos que necesitas (la solicitud a crear y el id del cliente)
        if(!clienteRepository.existsById(idCliente)){
            throw new RuntimeException("El Cliente no existe");
        }
        
        if(solicitud.getPresupuesto() == null||solicitud.getPresupuesto().compareTo(BigDecimal.ZERO) <= 0){
            throw new RuntimeException("El presupuesto debe ser mayor a 0");
        }

        if(solicitud.getFechaEvento() == null||solicitud.getFechaEvento().isBefore(LocalDate.now().plusDays(2))){
            throw new RuntimeException("El evento debe registrarse con al menos 2 días de anticipación.");
        }
        // 1. Buscamos al cliente real. Si no existe, se lanza la excepción inmediatamente.
        Cliente clienteExistente = clienteRepository.findById(idCliente).get();
        
        // 2. ¡Aquí se hace la conexión! Le inyectamos el cliente completo a la solicitud
        solicitud.setCliente(clienteExistente);
            
        //3. Asignamos los valores automáticos que planeamos
        solicitud.setEstadoSolicitud(EstadoSolicitud.PENDIENTE);

        solicitud.setFechaCreacion(LocalDate.now());
        
        // 4. Guardamos en la base de datos y retornamos
        return solicitudRepository.save(solicitud);
        
    }

    @Transactional
    public Solicitud cancelarSolicitud(Integer idSolicitud){

        if(!solicitudRepository.existsById(idSolicitud)){
            throw new RuntimeException("La solicitud no existe");
        }

        Solicitud solicitudExistente = solicitudRepository.findById(idSolicitud).get();

        if(solicitudExistente.getEstadoSolicitud()==EstadoSolicitud.ACEPTADA ||
            solicitudExistente.getEstadoSolicitud()==EstadoSolicitud.CANCELADA ||
             solicitudExistente.getEstadoSolicitud()==EstadoSolicitud.FINALIZADA){
             
                throw new RuntimeException("El evento ya se encuentra ne un estado inmodificable");
        }

        // Al declarar el método en el repositorio, 'var' ahora sabrá que esto es un List<Oferta>
       var ofertasAsociadas = ofertaRepository.findBySolicitud(solicitudExistente);
        for(Oferta oferta:ofertasAsociadas){
            oferta.setEstadoOferta(EstadoOferta.RECHAZADA);
        }
        //Corregido: Cambiamos el estado de la solicitud y la retornamos guardada
        solicitudExistente.setEstadoSolicitud(EstadoSolicitud.CANCELADA);
        return solicitudRepository.save(solicitudExistente);
    }

    /**
     * Tarea programada automáticamente que corre todos los días a la medianoche (00:00).
     * Busca los eventos cuya fecha ya pasó y que estaban contratados, para cerrarlos oficialmente.
     */
    @Scheduled(cron = "0 0 0 * * *") // Se ejecuta: segundo 0, minuto 0, hora 0, todos los días
    @Transactional
    public void finalizarEventosVencidos() {
        // 1. Obtener la fecha de corte (el día de hoy)
        LocalDate hoy = LocalDate.now();

        // 2. Traer de la base de datos todas las solicitudes que ya expiraron
        // Nota: Pasamos la fecha de hoy para que busque cualquier fecha estrictamente anterior (ayer o hacia atrás)
        var solicitudesVencidas = solicitudRepository.findByFechaEventoBefore(hoy);

        // 3. Procesar y cambiar el estado en cadena
        for (Solicitud solicitud : solicitudesVencidas) {
            // Regla de negocio de seguridad: Solo finalizamos las que realmente estaban pactadas (CONTRATADA)
            if (solicitud.getEstadoSolicitud() == EstadoSolicitud.ACEPTADA) {
                solicitud.setEstadoSolicitud(EstadoSolicitud.FINALIZADA);
                
                // Al estar bajo @Transactional, JPA detectará el cambio de estado 
                // y hará el UPDATE en la base de datos automáticamente al terminar el bucle.
            }
        }
    }

}
