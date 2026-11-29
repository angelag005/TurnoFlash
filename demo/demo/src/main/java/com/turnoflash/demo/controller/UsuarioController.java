package com.turnoflash.demo.controller;

import com.turnoflash.demo.model.Usuarios;
import com.turnoflash.demo.service.UsuarioService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    private final UsuarioService service;

    public UsuarioController(UsuarioService service) {
        this.service = service;
    }

    @GetMapping
    public List<Usuarios> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Usuarios> buscarPorId(@PathVariable Integer id) {
        return service.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Usuarios guardar(@RequestBody Usuarios usuario) {
        return service.guardar(usuario);
    }

    @PutMapping("/{id}")
    public Usuarios actualizar(
            @PathVariable Integer id,
            @RequestBody Usuarios usuario) {

        return service.actualizar(id, usuario);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}