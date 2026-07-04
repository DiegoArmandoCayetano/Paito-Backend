package com.proyecto.paitoEventos.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import com.proyecto.paitoEventos.entity.Oferta;
import com.proyecto.paitoEventos.service.OfertaService;
import java.util.List;

@RestController
@RequestMapping("/api/ofertas")
@CrossOrigin(origins="*")
public class OfertaController {
    @Autowired
    private OfertaService ofertaService;

    @PostMapping("/solicitud/{idSolicitud}/artista/{idArtista}")
    public ResponseEntity<?> crearOferta(@RequestBody Oferta oferta,
         @PathVariable Integer idSolicitud, @PathVariable Integer idArtista) {
        
        try{
        Oferta nuevaOferta = ofertaService.crearOferta(oferta, idSolicitud, idArtista);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevaOferta);
        }catch(RuntimeException e){
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    @PatchMapping("/{idOferta}/aceptar")
    public ResponseEntity<?> aceptarOferta(@PathVariable Integer idOferta){
        try{
        Oferta ofertaAceptada=ofertaService.aceptarOferta(idOferta);
        return ResponseEntity.status(HttpStatus.OK).body(ofertaAceptada);
        }catch(RuntimeException e){
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PatchMapping("/{idOferta}/retirar")
    public ResponseEntity<?> retirarOferta(@PathVariable Integer idOferta){
        try{
        Oferta ofertaRetirada = ofertaService.retirarOferta(idOferta);
        return ResponseEntity.status(HttpStatus.OK).body(ofertaRetirada);
        }catch(RuntimeException e){
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    // 1. Obtener una oferta específica por su ID
    @GetMapping("/{idOferta}")
    public ResponseEntity<?> obtenerOfertaPorId(@PathVariable Integer idOferta) {
        try {
            Oferta oferta = ofertaService.obtenerPorId(idOferta);
            return ResponseEntity.ok(oferta);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    // 2. Listar todas las ofertas de una Solicitud específica (Ver la competencia)
    @GetMapping("/solicitud/{idSolicitud}")
    public ResponseEntity<List<Oferta>> listarOfertasPorSolicitud(@PathVariable Integer idSolicitud) {
        List<Oferta> ofertas = ofertaService.listarPorSolicitud(idSolicitud);
        return ResponseEntity.ok(ofertas);
    }

    // 3. Listar todas las ofertas que ha enviado un Artista específico
    @GetMapping("/artista/{idArtista}")
    public ResponseEntity<List<Oferta>> listarOfertasPorArtista(@PathVariable Integer idArtista) {
        List<Oferta> ofertas = ofertaService.listarPorArtista(idArtista);
        return ResponseEntity.ok(ofertas);
    }

    // Endpoint para obtener la lista completa de ofertas
    @GetMapping
    public ResponseEntity<List<Oferta>> listarTodas() {
        List<Oferta> ofertas = ofertaService.listarTodas();
        return ResponseEntity.ok(ofertas);
    }
}
