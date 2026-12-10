package com.turnoflash.demo.controller;

import com.turnoflash.demo.model.Notificacion;
import com.turnoflash.demo.service.NotificacionService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;

import java.util.List;

@RestController
@RequestMapping("/api/notificaciones")
@Tag(
        name = "Notificaciones",
        description = "Operaciones para administrar las notificaciones de TurnoFlash"
)
public class NotificacionController {

    private final NotificacionService service;

    public NotificacionController(NotificacionService service) {
        this.service = service;
    }

    @Operation(
            summary = "Listar notificaciones",
            description = "Permite consultar todas las notificaciones registradas."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Lista de notificaciones consultada correctamente"
            )
    })
    @GetMapping
    public List<Notificacion> listar() {
        return service.listar();
    }

    @Operation(
            summary = "Buscar notificación por ID",
            description = "Permite consultar una notificación mediante su identificador."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Notificación encontrada correctamente"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "No existe una notificación con ese identificador"
            )
    })
    @GetMapping("/{id}")
    public ResponseEntity<Notificacion> buscarPorId(

            @Parameter(
                    description = "Identificador de la notificación",
                    example = "1",
                    required = true
            )
            @PathVariable Long id) {

        return service.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(
            summary = "Registrar notificación",
            description = "Permite registrar una nueva notificación en TurnoFlash."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Notificación registrada correctamente",
                    content = @Content(
                            schema = @Schema(implementation = Notificacion.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Error al registrar la notificación"
            )
    })
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "Información de la notificación que se desea registrar",
            required = true,
            content = @Content(
                    examples = @ExampleObject(
                            value = """
                                {
                                  "titulo": "Pedido listo",
                                  "mensaje": "Tu pedido ya se encuentra listo para recoger.",
                                  "leida": false
                                }
                                """
                    )
            )
    )
    @PostMapping
    public Notificacion guardar(@RequestBody Notificacion notificacion) {
        return service.guardar(notificacion);
    }

    @Operation(
            summary = "Actualizar notificación",
            description = "Permite modificar la información de una notificación existente."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Notificación actualizada correctamente"
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Error al actualizar la notificación"
            )
    })
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "Nuevos datos de la notificación",
            required = true,
            content = @Content(
                    examples = @ExampleObject(
                            value = """
                                {
                                  "titulo": "Pedido actualizado",
                                  "mensaje": "Tu pedido ya se encuentra listo para recoger.",
                                  "leida": true
                                }
                                """
                    )
            )
    )
    @PutMapping("/{id}")
    public Notificacion actualizar(
            @Parameter(
                    description = "Identificador de la notificación que se actualizará",
                    example = "1",
                    required = true
            )
            @PathVariable Long id,
            @RequestBody Notificacion notificacion) {

        return service.actualizar(id, notificacion);
    }

    @Operation(
            summary = "Eliminar notificación",
            description = "Permite eliminar una notificación mediante su identificador."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "204",
                    description = "Notificación eliminada correctamente"
            )
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(

            @Parameter(
                    description = "Identificador de la notificación que se eliminará",
                    example = "1",
                    required = true
            )
            @PathVariable Long id) {

        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}