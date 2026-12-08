package com.turnoflash.demo.controller;

import com.turnoflash.demo.model.Turno;
import com.turnoflash.demo.service.TurnoService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/turnos")

@Tag(
        name = "Gestión de Turnos",
        description = "Operaciones para administrar los turnos de TurnoFlash"
)

public class TurnoController {

    private final TurnoService service;

    public TurnoController(TurnoService service) {
        this.service = service;
    }

    @Operation(
            summary = "Listar todos los turnos",
            description = "Permite consultar todos los turnos registrados en el sistema TurnoFlash."
    )

    @ApiResponses(value = {

            @ApiResponse(
                    responseCode = "200",
                    description = "Lista de turnos consultada correctamente",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = Turno.class)
                    )
            )

    })

    @GetMapping
    public ResponseEntity<List<Turno>> listar() {

        return ResponseEntity.ok(service.listar());
    }

    @Operation(
            summary = "Consultar un turno",
            description = "Permite consultar un turno mediante su identificador único."
    )

    @ApiResponses(value = {

            @ApiResponse(
                    responseCode = "200",
                    description = "Turno encontrado correctamente",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = Turno.class)
                    )
            ),

            @ApiResponse(
                    responseCode = "404",
                    description = "No existe un turno con el identificador indicado"
            )

    })

    @GetMapping("/{id}")
    public ResponseEntity<Turno> buscarPorId(

            @Parameter(
                    description = "Identificador único del turno",
                    example = "1",
                    required = true
            )

            @PathVariable("id") Integer id_turno) {

        return service.buscarPorId(id_turno)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(
            summary = "Registrar un turno",
            description = "Permite registrar un nuevo turno en el sistema TurnoFlash."
    )

    @ApiResponses(value = {

            @ApiResponse(
                    responseCode = "201",
                    description = "Turno registrado correctamente",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = Turno.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Los datos enviados no cumplen las validaciones"
            )

    })

    @PostMapping
    public ResponseEntity<Turno> guardar(

            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Información del turno que se desea registrar",
                    required = true,
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = Turno.class)
                    )
            )

            @Valid @RequestBody Turno turno) {

        Turno nuevoTurno = service.guardar(turno);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(nuevoTurno);
    }

    @Operation(
            summary = "Actualizar un turno",
            description = "Permite modificar la información de un turno existente mediante su identificador."
    )

    @ApiResponses(value = {

            @ApiResponse(
                    responseCode = "200",
                    description = "Turno actualizado correctamente",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = Turno.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "No existe un turno con el identificador indicado"
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Los datos enviados no cumplen las validaciones"
            )

    })

    @PutMapping("/{id}")
    public ResponseEntity<Turno> actualizar(

            @Parameter(
                    description = "Identificador del turno que se desea actualizar",
                    example = "1",
                    required = true
            )

            @PathVariable("id") Integer id_turno,

            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Nuevos datos del turno",
                    required = true,
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = Turno.class)
                    )
            )

            @RequestBody Turno turno) {

        if (service.buscarPorId(id_turno).isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Turno turnoActualizado = service.actualizar(id_turno, turno);

        return ResponseEntity.ok(turnoActualizado);
    }

    @Operation(
            summary = "Eliminar un turno",
            description = "Permite eliminar un turno mediante su identificador único."
    )

    @ApiResponses(value = {

            @ApiResponse(
                    responseCode = "204",
                    description = "Turno eliminado correctamente"
            ),

            @ApiResponse(
                    responseCode = "404",
                    description = "No existe un turno con el identificador indicado"
            )

    })

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(

            @Parameter(
                    description = "Identificador del turno que se desea eliminar",
                    example = "1",
                    required = true
            )

            @PathVariable("id") Integer id_turno) {

        if (service.buscarPorId(id_turno).isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        service.eliminar(String.valueOf(id_turno));

        return ResponseEntity.noContent().build();
    }

}