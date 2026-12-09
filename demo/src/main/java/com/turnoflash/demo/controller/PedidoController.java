
package com.turnoflash.demo.controller;

import com.turnoflash.demo.model.Pedido;
import com.turnoflash.demo.service.PedidoService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.parameters.RequestBody;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pedidos")
@Tag(
        name = "Pedidos",
        description = "Operaciones para gestionar los pedidos de TurnoFlash"
)
public class PedidoController {

    private final PedidoService service;

    public PedidoController(PedidoService service) {
        this.service = service;
    }

    @Operation(
            summary = "Listar todos los pedidos",
            description = "Obtiene la lista completa de pedidos registrados."
    )
    @ApiResponse(
            responseCode = "200",
            description = "Lista de pedidos obtenida correctamente"
    )
    @GetMapping
    public List<Pedido> listar() {
        return service.listar();
    }

    @Operation(
            summary = "Consultar pedido por ID",
            description = "Busca un pedido mediante su identificador único."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Pedido encontrado correctamente"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "No existe un pedido con el ID indicado"
            )
    })
    @GetMapping("/{id}")
    public ResponseEntity<Pedido> buscarPorId(
            @Parameter(
                    description = "Identificador único del pedido",
                    example = "1",
                    required = true
            )
            @PathVariable Integer id) {

        return service.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(
            summary = "Registrar un pedido",
            description = "Registra un nuevo pedido en el sistema TurnoFlash."
    )
    @ApiResponse(
            responseCode = "200",
            description = "Pedido registrado correctamente"
    )
    @PostMapping
    public Pedido guardar(
            @RequestBody(
                    description = "Datos del pedido que se desea registrar",
                    required = true
            )
            @org.springframework.web.bind.annotation.RequestBody Pedido pedido) {

        return service.guardar(pedido);
    }

    @Operation(
            summary = "Actualizar un pedido",
            description = "Modifica los datos de un pedido existente."
    )
    @ApiResponse(
            responseCode = "200",
            description = "Pedido actualizado correctamente"
    )
    @PutMapping("/{id}")
    public Pedido actualizar(
            @Parameter(
                    description = "Identificador del pedido que se actualizará",
                    example = "1",
                    required = true
            )
            @PathVariable Integer id,

            @RequestBody(
                    description = "Nuevos datos del pedido",
                    required = true
            )
            @org.springframework.web.bind.annotation.RequestBody Pedido pedido) {

        return service.actualizar(id, pedido);
    }

    @Operation(
            summary = "Eliminar un pedido",
            description = "Elimina un pedido utilizando su identificador."
    )
    @ApiResponse(
            responseCode = "204",
            description = "Pedido eliminado correctamente"
    )
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(
            @Parameter(
                    description = "Identificador del pedido que se eliminará",
                    example = "1",
                    required = true
            )
            @PathVariable Integer id) {

        service.eliminar(id);

        return ResponseEntity.noContent().build();
    }
}
