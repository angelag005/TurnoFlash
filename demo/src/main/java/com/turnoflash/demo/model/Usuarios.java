package com.turnoflash.demo.model;

import jakarta.persistence.*;
import io.swagger.v3.oas.annotations.media.Schema;
import com.fasterxml.jackson.annotation.JsonProperty;

@Entity
@Table(name = "usuarios")
@Schema(description = "Información de los usuarios registrados en TurnoFlash")
public class Usuarios {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Identificador único del usuario", example = "1")
    private Integer id_usuario;

    @Schema(
            description = "Nombre completo del usuario",
            example = "María Fernanda"
    )
    private String nombre;

    @Schema(
            description = "Número de documento del usuario",
            example = "1098765432"
    )
    private String documento;

    @Schema(
            description = "Número de teléfono del usuario",
            example = "3104567890"
    )
    private String telefono;

    @Schema(
            description = "Correo electrónico del usuario",
            example = "usuario@gmail.com"
    )
    private String correo;

    @Schema(
            description = "Contraseña del usuario",
            example = "********",
            accessMode = Schema.AccessMode.WRITE_ONLY
    )
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String contrasena;

    @Enumerated(EnumType.STRING)
    @Schema(
            description = "Rol asignado al usuario",
            example = "Administrador"
    )
    private Rol rol;

    @Schema(
            description = "Estado actual del usuario",
            example = "Activo"
    )
    private String estado;

    public Usuarios() {
    }

    public Usuarios(String nombre, String documento, String telefono,
                    String correo, String contrasena,
                    Rol rol, String estado) {
        this.nombre = nombre;
        this.documento = documento;
        this.telefono = telefono;
        this.correo = correo;
        this.contrasena = contrasena;
        this.rol = rol;
        this.estado = estado;
    }

    public Integer getId_usuario() {
        return id_usuario;
    }

    public void setId_usuario(Integer id_usuario) {
        this.id_usuario = id_usuario;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    public Rol getRol() {
        return rol;
    }

    public void setRol(Rol rol) {
        this.rol = rol;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}