package com.turnoflash.demo.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "cuentas")
@Schema(description = "Información de una cuenta registrada en TurnoFlash")
public class Cuenta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_cuenta")
    @Schema(
            description = "Identificador único de la cuenta, autoincrementable",
            example = "1"
    )
    private Integer id_cuenta;


    @JoinColumn(name = "id_pedido")
    @Schema(description = "Pedido asociado a la cuenta")
    private Integer id_pedido;

    @Column(nullable = false, length = 20)
    @Schema(
            description = "Tipo de cuenta o movimiento",
            example = "INGRESO",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private String tipo;

    @Column(length = 150)
    @Schema(
            description = "Concepto o descripción de la cuenta",
            example = "Pago de pedido #10"
    )
    private String concepto;

    @Column(nullable = false, precision = 10, scale = 2)
    @Schema(
            description = "Valor monetario de la cuenta",
            example = "25000.00",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private BigDecimal valor;

    @Schema(
            description = "Fecha asociada al registro de la cuenta",
            example = "2026-12-10"
    )
    private LocalDate fecha;

    /*
    @ManyToOne
    @JoinColumn(name = "id_pedido")
    @Schema(description = "Pedido asociado a la cuenta")
    private Pedido pedido;
    */

    public Cuenta() {
    }

    public Integer getId_cuenta() {
        return id_cuenta;
    }

    public void setId_cuenta(Integer id_cuenta) {
        this.id_cuenta = id_cuenta;
    }

    public Integer getId_pedido() {
        return id_pedido;
    }

    public void setId_pedido(Integer id_pedido) {
        this.id_pedido = id_pedido;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getConcepto() {
        return concepto;
    }

    public void setConcepto(String concepto) {
        this.concepto = concepto;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }


}