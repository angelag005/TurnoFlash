package com.turnoflash.demo.service;

import com.turnoflash.demo.model.Pedido;
import com.turnoflash.demo.repository.PedidoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PedidoService {

    private final PedidoRepository repository;

    public PedidoService(PedidoRepository repository) {
        this.repository = repository;
    }

    public List<Pedido> listar() {
        return repository.findAll();
    }

    public Optional<Pedido> buscarPorId(Integer id) {
        return repository.findById(id);
    }

    public Pedido guardar(Pedido pedido) {
        return repository.save(pedido);
    }

    public Pedido actualizar(Integer id, Pedido pedido) {

        Pedido existente = repository.findById(id)
                .orElseThrow();

        existente.setUsuario(pedido.getUsuario());
        existente.setTurno(pedido.getTurno());
        existente.setFecha_recepcion(pedido.getFecha_recepcion());
        existente.setFecha_entrega(pedido.getFecha_entrega());
        existente.setTotal(pedido.getTotal());
        existente.setEstado(pedido.getEstado());
        existente.setObservaciones(pedido.getObservaciones());

        return repository.save(existente);
    }

    public void eliminar(Integer id) {
        repository.deleteById(id);
    }
}
