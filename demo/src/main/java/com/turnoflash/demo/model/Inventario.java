
package com.turnoflash.demo.model;

import jakarta.persistence.*;
import io.swagger.v3.oas.annotations.media.Schema;
import java.time.LocalDate;

@Entity
@Table(name = "inventario")
@Schema(description = "Información de los movimientos del inventario")
public class Inventario {

    @Id
    @Column(name = "id_movimiento")
    @Schema(description = "Identificador del movimiento", example = "1")
    private Long idMovimiento;

    @ManyToOne
    @JoinColumn(name = "id_producto", nullable = false)
    @Schema(description = "Producto relacionado con el movimiento")
    private Producto producto;

    @Column(length = 20)
    @Schema(description = "Tipo de movimiento", example = "ENTRADA")
    private String tipo;

    @Column(nullable = false)
    @Schema(description = "Cantidad de productos del movimiento", example = "10")
    private Integer cantidad;

    @Schema(description = "Fecha en que se realiza el movimiento", example = "2026-12-09")
    private LocalDate fecha;

    @Schema(description = "Descripción del movimiento", example = "Ingreso de productos")
    private String descripcion;

    public Inventario() {
    }

    public Inventario(Producto producto, String tipo,
                      Integer cantidad, LocalDate fecha,
                      String descripcion) {
        this.producto = producto;
        this.tipo = tipo;
        this.cantidad = cantidad;
        this.fecha = fecha;
        this.descripcion = descripcion;
    }

    public Long getIdMovimiento() {
        return idMovimiento;
    }

    public void setIdMovimiento(Long idMovimiento) {
        this.idMovimiento = idMovimiento;
    }

    public Producto getProducto() {
        return producto;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
}
