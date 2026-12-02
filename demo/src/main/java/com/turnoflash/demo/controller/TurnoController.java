package com.turnoflash.demo.controller;

import com.turnoflash.demo.model.Turno;
import com.turnoflash.demo.service.TurnoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/turno")
public class TurnoController {
    private final TurnoService service;

    public TurnoController(TurnoService service){
        this.service = service;
    }

    @GetMapping
    public List<Turno> listar(){
        return service.listar();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Turno>buscarPorId (@PathVariable Integer id_turno){
        return service.buscarPorId(id_turno).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Turno guardar(@RequestBody Turno turno){
        return service.guardar(turno);
    }

    @PutMapping("/{id}")
    public Turno actualizar(@PathVariable Integer id_turno, @RequestBody Turno turno){
        return service.actualizar(id_turno, turno);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id_turno){
        service.eliminar(String.valueOf(id_turno));

        return ResponseEntity.noContent().build();
    }
}
