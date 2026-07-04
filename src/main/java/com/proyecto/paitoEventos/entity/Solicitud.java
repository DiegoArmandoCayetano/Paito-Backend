package com.proyecto.paitoEventos.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;
import java.time.LocalTime;
import java.math.BigDecimal;
import com.fasterxml.jackson.annotation.JsonFormat;

@Entity
@Table(name="solicitudes")
@Getter
@Setter

public class Solicitud {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_solicitud")
    private Integer idSolicitud;

    //Muchas solicitudes pertenecen a un único Cliente
    @ManyToOne
    @JoinColumn(name="id_cliente", nullable = false) // 2. 👈 Quito @MapsId y deja solo el @JoinColumn limpio
    private Cliente cliente;

    @Column(nullable=false, length=150)
    private String titulo;

    @Column(nullable=false, columnDefinition="TEXT")
    private String descripcion;

    @Column(name="fecha_evento", nullable=false)
    @JsonFormat(pattern = "dd/MM/yyyy")
    private LocalDate fechaEvento;

    @Column(name="hora_inicio", nullable=false)
    @JsonFormat(pattern = "HH:mm:ss")
    private LocalTime horaInicio;

    @Column(name="hora_fin", nullable=false)
    @JsonFormat(pattern = "HH:mm:ss")
    private LocalTime horaFin;

    @Column(nullable=false, length=255)
    private String direccion;

    @Column(nullable=false, length=100)
    private String ciudad;

    @Column(nullable=false)
    private BigDecimal presupuesto;

    @Column(name="cantidad_asistentes",nullable=false)
    private Integer cantidadAsistentes;

    @Enumerated(EnumType.STRING)
    @Column(name="estado_solicitud", nullable = false)
    private EstadoSolicitud estadoSolicitud = EstadoSolicitud.PENDIENTE;

    @Column(name="fecha_creacion", nullable=false)
    @JsonFormat(pattern = "dd/MM/yyyy")
    private LocalDate fechaCreacion;
}
