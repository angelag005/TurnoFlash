package com.turnoflash.demo.controller;

import com.turnoflash.demo.model.Cuenta;
import com.turnoflash.demo.service.CuentaService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cuentas")
@Tag(
        name = "Gestión de Cuentas",
        description = "Operaciones para administrar cuentas en TurnoFlash"
)
public class CuentaController {

    private final CuentaService service;

    public CuentaController(CuentaService service) {
        this.service = service;
    }

    @Operation(
            summary = "Listar cuentas",
            description = "Obtiene el listado completo de cuentas registradas."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Listado de cuentas obtenido correctamente",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = Cuenta.class)
                    )
            )
    })
    @GetMapping
    public List<Cuenta> listar() {
        return service.listar();
    }

    @Operation(
            summary = "Consultar una cuenta por ID",
            description = "Permite obtener los datos de una cuenta mediante su identificador único."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Cuenta encontrada correctamente",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = Cuenta.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "No existe una cuenta con el identificador indicado"
            )
    })

    @GetMapping("/{id}")
    public ResponseEntity<Cuenta> buscarPorId(
            @Parameter(
                    description = "Identificador único de la cuenta",
                    example = "1",
                    required = true
            )
            @PathVariable Integer id) {

        return service.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(
            summary = "Registrar una cuenta",
            description = "Permite registrar una nueva cuenta en el sistema."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Cuenta registrada correctamente",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = Cuenta.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Los datos enviados no son válidos"
            )
    })

    @PostMapping
    public Cuenta guardar(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Información de la cuenta que se desea registrar",
                    required = true,
                    content = @Content(
                            schema = @Schema(implementation = Cuenta.class)
                    )
            )
            @RequestBody Cuenta cuenta) {
        return service.guardar(cuenta);
    }

    @Operation(
            summary = "Actualizar una cuenta",
            description = "Actualiza la información de una cuenta existente mediante su identificador."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Cuenta actualizada correctamente",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = Cuenta.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Cuenta no encontrada"
            )
    })
    @PutMapping("/{id}")
    public Cuenta actualizar(
            @Parameter(
                    description = "Identificador único de la cuenta a actualizar",
                    example = "1",
                    required = true
            )
            @PathVariable Integer id,
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Información actualizada de la cuenta",
                    required = true,
                    content = @Content(
                            schema = @Schema(implementation = Cuenta.class)
                    )
            )
            @RequestBody Cuenta cuenta) {

        return service.actualizar(id, cuenta);
    }

    @Operation(
            summary = "Eliminar una cuenta",
            description = "Elimina una cuenta mediante su identificador único."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "204",
                    description = "Cuenta eliminada correctamente"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Cuenta no encontrada"
            )
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(
            @Parameter(
                    description = "Identificador único de la cuenta a eliminar",
                    example = "1",
                    required = true
            )
            @PathVariable Integer id) {

        service.eliminar(id);

        return ResponseEntity.noContent().build();
    }
}