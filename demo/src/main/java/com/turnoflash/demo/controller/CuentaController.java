package com.turnoflash.demo.controller;

import com.turnoflash.demo.model.Cuenta;
import com.turnoflash.demo.service.CuentaService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cuentas")
public class CuentaController {

    private final CuentaService service;

    public CuentaController(CuentaService service) {
        this.service = service;
    }

    @GetMapping
    public List<Cuenta> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Cuenta> buscarPorId(@PathVariable Integer id) {

        return service.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Cuenta guardar(@RequestBody Cuenta cuenta) {
        return service.guardar(cuenta);
    }

    @PutMapping("/{id}")
    public Cuenta actualizar(
            @PathVariable Integer id,
            @RequestBody Cuenta cuenta) {

        return service.actualizar(id, cuenta);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {

        service.eliminar(id);

        return ResponseEntity.noContent().build();
    }
}