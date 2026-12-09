
package com.turnoflash.demo.controller;

import com.turnoflash.demo.model.Producto;
import com.turnoflash.demo.service.ProductoService;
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
@RequestMapping("/api/productos")
@Tag(
        name = "Productos",
        description = "Operaciones para administrar los productos de TurnoFlash"
)
public class ProductoController {

    private final ProductoService service;

    public ProductoController(ProductoService service) {
        this.service = service;
    }

    @Operation(
            summary = "Listar productos",
            description = "Permite consultar todos los productos registrados."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Lista de productos consultada correctamente"
            )
    })
    @GetMapping
    public List<Producto> listar() {
        return service.listar();
    }

    @Operation(
            summary = "Buscar producto por ID",
            description = "Permite consultar un producto mediante su identificador."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Producto encontrado",
                    content = @Content(
                            schema = @Schema(implementation = Producto.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Error al consultar el producto"
            )
    })
    @GetMapping("/{id}")
    public ResponseEntity<Producto> buscarPorId(
            @Parameter(
                    description = "Identificador del producto",
                    example = "1",
                    required = true
            )
            @PathVariable Long id) {

        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @Operation(
            summary = "Registrar producto",
            description = "Permite registrar un nuevo producto en TurnoFlash."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Producto registrado correctamente",
                    content = @Content(
                            schema = @Schema(implementation = Producto.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Error al registrar el producto"
            )
    })
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "Información del producto que se desea registrar",
            required = true,
            content = @Content(
                    examples = @ExampleObject(
                            value = """
                                    {
                                      "nombre": "Teclado",
                                      "descripcion": "Teclado inalámbrico",
                                      "cantidad": 20,
                                      "precio": 85000.00,
                                      "stockMinimo": 5
                                    }
                                    """
                    )
            )
    )
    @PostMapping
    public Producto guardar(@RequestBody Producto producto) {
        return service.guardar(producto);
    }

    @Operation(
            summary = "Actualizar producto",
            description = "Permite modificar la información de un producto existente."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Producto actualizado correctamente"
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Error al actualizar el producto"
            )
    })
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "Nuevos datos del producto",
            required = true,
            content = @Content(
                    examples = @ExampleObject(
                            value = """
                                    {
                                      "nombre": "Teclado mecánico",
                                      "descripcion": "Teclado actualizado",
                                      "cantidad": 25,
                                      "precio": 95000.00,
                                      "stockMinimo": 5
                                    }
                                    """
                    )
            )
    )
    @PutMapping("/{id}")
    public Producto actualizar(
            @Parameter(
                    description = "Identificador del producto que se actualizará",
                    example = "1",
                    required = true
            )
            @PathVariable Long id,
            @RequestBody Producto producto) {

        return service.actualizar(id, producto);
    }

    @Operation(
            summary = "Eliminar producto",
            description = "Permite eliminar un producto mediante su identificador."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "204",
                    description = "Producto eliminado correctamente"
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Error al eliminar el producto"
            )
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(
            @Parameter(
                    description = "Identificador del producto que se eliminará",
                    example = "1",
                    required = true
            )
            @PathVariable Long id) {

        service.eliminar(id);

        return ResponseEntity.noContent().build();
    }
}
