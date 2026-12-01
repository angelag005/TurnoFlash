package com.turnoflash.demo.model;

import jakarta.persistence.*;

import java.sql.Time;
import java.util.Date;

@Entity
@Table(name = "turnos")
public class Turno {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id_turno;

    private Integer numero_turno;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_usuario")
    private Usuarios id_usuario;

    private Date fecha;

    private Time hora;

    private String estado;

    public Turno(){
    }

    public Turno(Integer id_turno, Integer numero_turno, Usuarios id_usuario, Date fecha, Time hora, String estado) {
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
