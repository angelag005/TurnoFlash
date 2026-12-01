package com.turnoflash.demo.service;

import com.turnoflash.demo.model.Turno;
import com.turnoflash.demo.repository.TurnoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TurnoService {

    private final TurnoRepository repository;

    public TurnoService(TurnoRepository repository) {
        this.repository = repository;
    }

    public List<Turno> listar(){
        return repository.findAll();
    }

    public Optional<Turno> buscarPorId(Integer id_turno){
        return repository.findById(id_turno);
    }

    public Turno guardar(Turno turno){
        return repository.save(turno);
    }

    public Turno actualizar(Integer id_turno, Turno turno){
        Turno existente = repository.findById(id_turno).orElseThrow();

        existente.setNumero_turno(turno.getNumero_turno());
        existente.setId_usuario(turno.getId_usuario());
        existente.setFecha(turno.getFecha());
        existente.setHora(turno.getHora());
        existente.setEstado(turno.getEstado());

        return repository.save(existente);
    }

    public void eliminar(String id_turno){
        repository.deleteById(Integer.valueOf(id_turno));
    }
}
