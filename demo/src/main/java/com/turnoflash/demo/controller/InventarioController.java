package com.turnoflash.demo.controller;



import com.turnoflash.demo.model.Inventario;
import com.turnoflash.demo.service.InventarioService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

        import java.util.List;

@RestController
@RequestMapping("/api/inventario")
public class InventarioController {

    private final InventarioService service;

    public InventarioController(InventarioService service) {
        this.service = service;
    }

    @GetMapping
    public List<Inventario> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Inventario> buscarPorId(
            @PathVariable Long id) {

        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @PostMapping
    public Inventario guardar(
            @RequestBody Inventario movimiento) {

        return service.guardar(movimiento);
    }

    @PutMapping("/{id}")
    public Inventario actualizar(
            @PathVariable Long id,
            @RequestBody Inventario movimiento) {

        return service.actualizar(id, movimiento);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(
            @PathVariable Long id) {

        service.eliminar(id);

        return ResponseEntity.noContent().build();
    }
}