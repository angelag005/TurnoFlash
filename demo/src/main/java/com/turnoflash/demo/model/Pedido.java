package com.turnoflash.demo.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import io.swagger.v3.oas.annotations.media.Schema;


@Entity
@Table(name = "pedidos")
@Schema(description = "Información de los pedidos registrados en TurnoFlash")
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_pedido")
    @Schema(
            description = "Identificador único del pedido",
            example = "1",
            accessMode = Schema.AccessMode.READ_ONLY
    )
    private Integer id_pedido;

    @ManyToOne
    @JoinColumn(name = "id_usuario", nullable = false)
    @Schema(description = "Usuario asociado al pedido")
    private Usuarios usuario;

    @ManyToOne
    @JoinColumn(name = "id_turno")
    @Schema(description = "Turno asociado al pedido")
    private Turno turno;

    @Column(name = "fecha_recepcion", nullable = false)
    @Schema(
            description = "Fecha en que se recibe el pedido",
            example = "2026-12-09",
            type = "string",
            format = "date"
    )
    private LocalDate fecha_recepcion;

    @Column(name = "fecha_entrega")
    @Schema(
            description = "Fecha programada para entregar el pedido",
            example = "2026-12-12",
            type = "string",
            format = "date"
    )
    private LocalDate fecha_entrega;

    @Column(precision = 10, scale = 2)
    @Schema(
            description = "Valor total del pedido",
            example = "85000.00"
    )
    private BigDecimal total;

    @Column(length = 40)
    @Schema(
            description = "Estado actual del pedido",
            example = "Recibido"
    )
    private String estado = "Recibido";

    @Column(columnDefinition = "TEXT")
    @Schema(
            description = "Observaciones adicionales del pedido",
            example = "Prendas recibidas para lavado"
    )
    private String observaciones;

    // CONSERVA TODOS TUS GETTERS Y SETTERS ORIGINALES





    public Pedido() {
    }

    public Integer getId_pedido() {
        return id_pedido;
    }

    public void setId_pedido(Integer id_pedido) {
        this.id_pedido = id_pedido;
    }

    public Usuarios getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuarios usuario) {
        this.usuario = usuario;
    }

    public Turno getTurno() {
        return turno;
    }

    public void setTurno(Turno turno) {
        this.turno = turno;
    }

    public LocalDate getFecha_recepcion() {
        return fecha_recepcion;
    }

    public void setFecha_recepcion(LocalDate fecha_recepcion) {
        this.fecha_recepcion = fecha_recepcion;
    }

    public LocalDate getFecha_entrega() {
        return fecha_entrega;
    }

    public void setFecha_entrega(LocalDate fecha_entrega) {
        this.fecha_entrega = fecha_entrega;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

}