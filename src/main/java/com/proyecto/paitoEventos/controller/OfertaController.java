package com.proyecto.paitoEventos.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import com.proyecto.paitoEventos.entity.Oferta;
import com.proyecto.paitoEventos.service.OfertaService;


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
    
}
