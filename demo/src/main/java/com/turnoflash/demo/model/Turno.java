package com.turnoflash.demo.model;

import jakarta.persistence.*;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.NotBlank;

import java.sql.Time;
import java.util.Date;

@Entity
@Table(name = "turnos")

@Schema(description = "Información de los turnos registrados en TurnoFlash")
public class Turno {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(
            description = "Identificador único del turno",
            example = "1",
            accessMode = Schema.AccessMode.READ_ONLY
    )
    private Integer id_turno;

    @Schema(
            description = "Número asignado al turno",
            example = "25"
    )
    @NotNull(message = "El número del turno es obligatorio")
    private Integer numero_turno;

    @NotNull(message = "El usuario es obligatorio")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_usuario")
    @Schema(
            description = "Usuario asociado al turno"
    )
    private Usuarios id_usuario;

    @NotNull(message = "La fecha es obligatoria")
    @Temporal(TemporalType.DATE)
    @Schema(
            description = "Fecha en la que se genera el turno",
            example = "2026-12-04",
            type = "string",
            format = "date"
    )
    private Date fecha;

    @NotNull(message = "La hora es obligatoria")
    @Schema(
            description = "Hora en la que se genera el turno",
            example = "13:30:00",
            type = "string"
    )
    private Time hora;

    @NotBlank(message = "El estado del turno es obligatorio")
    @Schema(
            description = "Estado actual del turno",
            example = "Pendiente"
    )
    private String estado;

    public Turno() {
    }

    public Turno(Integer id_turno, Integer numero_turno,
                 Usuarios id_usuario, Date fecha,
                 Time hora, String estado) {

        this.id_turno = id_turno;
        this.numero_turno = numero_turno;
        this.id_usuario = id_usuario;
        this.fecha = fecha;
        this.hora = hora;
        this.estado = estado;
    }

    public Integer getId_turno() {
        return id_turno;
    }

    public void setId_turno(Integer id_turno) {
        this.id_turno = id_turno;
    }

    public Integer getNumero_turno() {
        return numero_turno;
    }

    public void setNumero_turno(Integer numero_turno) {
        this.numero_turno = numero_turno;
    }

    public Usuarios getId_usuario() {
        return id_usuario;
    }

    public void setId_usuario(Usuarios id_usuario) {
        this.id_usuario = id_usuario;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public Time getHora() {
        return hora;
    }

    public void setHora(Time hora) {
        this.hora = hora;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}