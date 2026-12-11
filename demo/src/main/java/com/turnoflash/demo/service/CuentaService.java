package com.turnoflash.demo.service;

import com.turnoflash.demo.model.Cuenta;
import com.turnoflash.demo.model.Pedido;
import com.turnoflash.demo.repository.CuentaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class CuentaService {

    private final CuentaRepository repository;

    @Autowired
    private  PedidoService pedidoService;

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

        if (cuenta.getId_pedido() == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Debe enviar un pedido con id_pedido válido");
        }

        Pedido pedidoExistente = pedidoService.buscarPorId(cuenta.getId_pedido())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Pedido no encontrado con id: " + cuenta.getId_pedido()));

        return repository.save(cuenta);
    }

    public Cuenta actualizar(Integer id, Cuenta cuenta) {

        Cuenta existente = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Cuenta no encontrada con id: " + id));

        Pedido pedidoExistente = pedidoService.buscarPorId(cuenta.getId_pedido())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Pedido no encontrado con id: " + cuenta.getId_pedido()));

        existente.setTipo(cuenta.getTipo());
        existente.setConcepto(cuenta.getConcepto());
        existente.setValor(cuenta.getValor());
        existente.setFecha(cuenta.getFecha());
        existente.setId_pedido(pedidoExistente.getId_pedido());

        System.out.println("Hola desde consola ********************* " + pedidoExistente.getId_pedido());

        return repository.save(existente);
    }

    public void eliminar(Integer id) {
        Cuenta existente = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Cuenta no encontrada con id: " + id));

        System.out.println("Hola desde consola ********************* " + existente.getId_cuenta());

        repository.deleteById(existente.getId_cuenta());
    }
}