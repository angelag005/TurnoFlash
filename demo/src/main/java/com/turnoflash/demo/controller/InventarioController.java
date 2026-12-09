
package com.turnoflash.demo.controller;

import com.turnoflash.demo.model.Inventario;
import com.turnoflash.demo.service.InventarioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/inventario")
@Tag(
        name = "Inventario",
        description = "Operaciones para administrar los movimientos del inventario"
)
public class InventarioController {

    private final InventarioService service;

    public InventarioController(InventarioService service) {
        this.service = service;
    }

    @Operation(
            summary = "Listar movimientos",
            description = "Permite consultar todos los movimientos del inventario."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Movimientos consultados correctamente"
            )
    })
    @GetMapping
    public List<Inventario> listar() {
        return service.listar();
    }

    @Operation(
            summary = "Buscar movimiento por ID",
            description = "Permite consultar un movimiento mediante su identificador."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Movimiento encontrado",
                    content = @Content(
                            schema = @Schema(implementation = Inventario.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Error al consultar el movimiento"
            )
    })
    @GetMapping("/{id}")
    public ResponseEntity<Inventario> buscarPorId(
            @Parameter(
                    description = "Identificador del movimiento",
                    example = "1",
                    required = true
            )
            @PathVariable Long id) {

        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @Operation(
            summary = "Registrar movimiento",
            description = "Permite registrar una entrada o salida de productos del inventario."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Movimiento registrado correctamente",
                    content = @Content(
                            schema = @Schema(implementation = Inventario.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Error en el registro del movimiento"
            )
    })
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "Datos del movimiento de inventario",
            required = true,
            content = @Content(
                    examples = @ExampleObject(
                            value = """
                                    {
                                      "producto": {
                                        "idProducto": 1
                                      },
                                      "tipo": "ENTRADA",
                                      "cantidad": 10,
                                      "fecha": "2026-12-09",
                                      "descripcion": "Ingreso de productos"
                                    }
                                    """
                    )
            )
    )
    @PostMapping
    public Inventario guardar(@RequestBody Inventario movimiento) {
        return service.guardar(movimiento);
    }

    @Operation(
            summary = "Actualizar movimiento",
            description = "Permite modificar un movimiento de inventario existente."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Movimiento actualizado correctamente"
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Error al actualizar el movimiento"
            )
    })
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "Nuevos datos del movimiento",
            required = true,
            content = @Content(
                    examples = @ExampleObject(
                            value = """
                                    {
                                      "producto": {
                                        "idProducto": 1
                                      },
                                      "tipo": "SALIDA",
                                      "cantidad": 2,
                                      "fecha": "2026-12-09",
                                      "descripcion": "Salida de productos"
                                    }
                                    """
                    )
            )
    )
    @PutMapping("/{id}")
    public Inventario actualizar(
            @Parameter(
                    description = "Identificador del movimiento que se actualizará",
                    example = "1",
                    required = true
            )
            @PathVariable Long id,
            @RequestBody Inventario movimiento) {

        return service.actualizar(id, movimiento);
    }

    @Operation(
            summary = "Eliminar movimiento",
            description = "Permite eliminar un movimiento y revertir su efecto en las existencias."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "204",
                    description = "Movimiento eliminado correctamente"
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Error al eliminar el movimiento"
            )
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(
            @Parameter(
                    description = "Identificador del movimiento que se eliminará",
                    example = "1",
                    required = true
            )
            @PathVariable Long id) {

        service.eliminar(id);

        return ResponseEntity.noContent().build();
    }
}
