package com.turnoflash.demo.controller;

import com.turnoflash.demo.model.Usuarios;
import com.turnoflash.demo.service.UsuarioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
@Tag(
        name = "Gestión de Usuarios",
        description = "Operaciones para administrar los usuarios de TurnoFlash"
)
public class UsuarioController {

    private final UsuarioService service;

    public UsuarioController(UsuarioService service) {
        this.service = service;
    }

    @Operation(
            summary = "Listar usuarios",
            description = "Permite consultar todos los usuarios registrados en el sistema."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "Lista de usuarios obtenida correctamente")
    })
    @GetMapping
    public List<Usuarios> listar() {
        return service.listar();
    }

    @Operation(
            summary = "Buscar usuario por ID",
            description = "Permite consultar un usuario mediante su identificador único."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Usuario encontrado correctamente",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = Usuarios.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "No existe un usuario con el ID indicado"
            )
    })
    @GetMapping("/{id}")
    public ResponseEntity<Usuarios> buscarPorId(
            @Parameter(
                    description = "Identificador único del usuario",
                    example = "1",
                    required = true
            )
            @PathVariable Integer id) {

        return service.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(
            summary = "Registrar usuario",
            description = "Permite registrar un nuevo usuario en el sistema TurnoFlash."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Usuario registrado correctamente",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = Usuarios.class)
                    )
            )
    })
    @PostMapping
    public Usuarios guardar(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Datos necesarios para registrar un usuario",
                    required = true,
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = Usuarios.class)
                    )
            )
            @RequestBody Usuarios usuario) {

        return service.guardar(usuario);
    }

    @Operation(
            summary = "Actualizar usuario",
            description = "Permite modificar la información de un usuario registrado."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Usuario actualizado correctamente",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = Usuarios.class)
                    )
            )
    })
    @PutMapping("/{id}")
    public Usuarios actualizar(
            @Parameter(
                    description = "Identificador del usuario que se desea actualizar",
                    example = "1",
                    required = true
            )
            @PathVariable Integer id,

            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Datos actualizados del usuario",
                    required = true,
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = Usuarios.class)
                    )
            )
            @RequestBody Usuarios usuario) {

        return service.actualizar(id, usuario);
    }

    @Operation(
            summary = "Eliminar usuario",
            description = "Permite eliminar un usuario mediante su identificador."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "204",
                    description = "Usuario eliminado correctamente"
            )
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(
            @Parameter(
                    description = "Identificador del usuario que se desea eliminar",
                    example = "1",
                    required = true
            )
            @PathVariable Integer id) {

        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}