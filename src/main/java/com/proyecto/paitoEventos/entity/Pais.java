package com.proyecto.paitoEventos.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "paises")
@Getter
@Setter
public class Pais {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_pais")
    private Integer idPais;

    @Column(nullable = false, unique = true, length = 80)
    private String nombre;

    @Column(name = "codigo_iso", nullable = false, unique = true, length = 3)
    private String codigoIso;
}
