package com.turnoflash.demo.service;

import com.turnoflash.demo.model.Cuenta;
import com.turnoflash.demo.repository.CuentaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CuentaService {

    private final CuentaRepository repository;

    public CuentaService(CuentaRepository repository) {
        this.repository = repository;
    }

    public List<Cuenta> listar() {
        return repository.findAll();
    }

    public Optional<Cuenta> buscarPorId(Integer id) {
        return repository.findById(id);
    }

    public Cuenta guardar(Cuenta cuenta) {
        return repository.save(cuenta);
    }

    public Cuenta actualizar(Integer id, Cuenta cuenta) {

        Cuenta existente = repository.findById(id)
                .orElseThrow();

        existente.setTipo(cuenta.getTipo());
        existente.setConcepto(cuenta.getConcepto());
        existente.setValor(cuenta.getValor());
        existente.setFecha(cuenta.getFecha());
        existente.setPedido(cuenta.getPedido());

        return repository.save(existente);
    }

    public void eliminar(Integer id) {
        repository.deleteById(id);
    }
}