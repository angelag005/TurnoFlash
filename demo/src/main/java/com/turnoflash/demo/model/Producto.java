
package com.turnoflash.demo.model;

import jakarta.persistence.*;
import io.swagger.v3.oas.annotations.media.Schema;
import java.math.BigDecimal;

@Entity
@Table(name = "productos")
@Schema(description = "Información de los productos registrados en TurnoFlash")
public class Producto {

    @Id
    @Column(name = "id_producto")
    @Schema(description = "Identificador del producto", example = "1")
    private Long idProducto;

    @Column(nullable = false, length = 100)
    @Schema(description = "Nombre del producto", example = "Teclado")
    private String nombre;

    @Schema(description = "Descripción del producto", example = "Teclado inalámbrico")
    private String descripcion;

    @Column(nullable = false)
    @Schema(description = "Cantidad disponible del producto", example = "20")
    private Integer cantidad;

    @Column(precision = 10, scale = 2)
    @Schema(description = "Precio del producto", example = "85000.00")
    private BigDecimal precio;

    @Column(name = "stock_minimo")
    @Schema(description = "Cantidad mínima de existencias", example = "5")
    private Integer stockMinimo;

    public Producto() {
    }

    public Producto(String nombre, String descripcion,
                    Integer cantidad, BigDecimal precio,
                    Integer stockMinimo) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.cantidad = cantidad;
        this.precio = precio;
        this.stockMinimo = stockMinimo;
    }

    public Long getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(Long idProducto) {
        this.idProducto = idProducto;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    public BigDecimal getPrecio() {
        return precio;
    }

    public void setPrecio(BigDecimal precio) {
        this.precio = precio;
    }

    public Integer getStockMinimo() {
        return stockMinimo;
    }

    public void setStockMinimo(Integer stockMinimo) {
        this.stockMinimo = stockMinimo;
    }
}
