package com.example.turnoflash_cuentas.Controller;

import com.example.turnoflash_cuentas.Model.Cuentas;
import com.example.turnoflash_cuentas.Service.CuentaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cuentas")
@CrossOrigin(origins = "*")
public class CuentaController {

    private final CuentaService cuentaService;

    public CuentaController(CuentaService cuentaService) {
        this.cuentaService = cuentaService;
    }

    // POST: Registrar nueva cuenta/movimiento
    @PostMapping
    public ResponseEntity<Cuentas> crear(@RequestBody Cuentas cuenta) {
        return ResponseEntity.status(HttpStatus.CREATED).body(cuentaService.guardar(cuenta));
    }

    // GET: Listar todas las cuentas
    @GetMapping
    public ResponseEntity<List<Cuentas>> listarTodas() {
        return ResponseEntity.ok(cuentaService.listarTodas());
    }

    // GET: Obtener por ID
    @GetMapping("/{id}")
    public ResponseEntity<?> obtenerPorId(@PathVariable Integer id) {
        try {
            return ResponseEntity.ok(cuentaService.obtenerPorId(id));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    // GET: Filtrar por tipo (ej: /api/cuentas/tipo/INGRESO)
    @GetMapping("/tipo/{tipo}")
    public ResponseEntity<List<Cuentas>> buscarPorTipo(@PathVariable String tipo) {
        return ResponseEntity.ok(cuentaService.buscarPorTipo(tipo));
    }

    // GET: Filtrar por pedido (ej: /api/cuentas/pedido/5)
    @GetMapping("/pedido/{idPedido}")
    public ResponseEntity<List<Cuentas>> buscarPorPedido(@PathVariable Integer idPedido) {
        return ResponseEntity.ok(cuentaService.buscarPorPedido(idPedido));
    }

    // PUT: Actualizar cuenta
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Integer id, @RequestBody Cuentas cuenta) {
        try {
            return ResponseEntity.ok(cuentaService.actualizar(id, cuenta));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    // DELETE: Eliminar cuenta
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Integer id) {
        try {
            cuentaService.eliminar(id);
            return ResponseEntity.noContent().build();
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }
}