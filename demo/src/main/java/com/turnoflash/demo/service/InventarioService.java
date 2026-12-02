package com.turnoflash.demo.service;
import com.turnoflash.demo.model.Inventario;
import com.turnoflash.demo.model.Producto;
import com.turnoflash.demo.repository.InventarioRepository;
import com.turnoflash.demo.repository.ProductoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class InventarioService {

    private final InventarioRepository inventarioRepository;
    private final ProductoRepository productoRepository;

    public InventarioService(
            InventarioRepository inventarioRepository,
            ProductoRepository productoRepository) {
        this.inventarioRepository = inventarioRepository;
        this.productoRepository = productoRepository;
    }

    public List<Inventario> listar() {
        return inventarioRepository.findAll();
    }

    public Inventario buscarPorId(Long id) {
        return inventarioRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Movimiento no encontrado"));
    }

    @Transactional
    public Inventario guardar(Inventario movimiento) {

        if (movimiento.getCantidad() == null
                || movimiento.getCantidad() <= 0) {
            throw new RuntimeException(
                    "La cantidad debe ser mayor que cero");
        }

        if (movimiento.getProducto() == null
                || movimiento.getProducto().getIdProducto() == null) {
            throw new RuntimeException(
                    "Debe indicar el ID del producto");
        }

        Producto producto = productoRepository
                .findById(movimiento.getProducto().getIdProducto())
                .orElseThrow(() ->
                        new RuntimeException("Producto no encontrado"));

        movimiento.setProducto(producto);

        if (movimiento.getFecha() == null) {
            movimiento.setFecha(LocalDate.now());
        }

        movimiento.setTipo(
                movimiento.getTipo().toUpperCase());

        aplicarMovimiento(
                producto,
                movimiento.getTipo(),
                movimiento.getCantidad());

        productoRepository.save(producto);

        return inventarioRepository.save(movimiento);
    }

    @Transactional
    public Inventario actualizar(Long id, Inventario nuevo) {

        Inventario existente = buscarPorId(id);

        // Revertir el movimiento anterior
        aplicarMovimiento(
                existente.getProducto(),
                existente.getTipo(),
                -existente.getCantidad());

        Producto producto = productoRepository
                .findById(nuevo.getProducto().getIdProducto())
                .orElseThrow(() ->
                        new RuntimeException("Producto no encontrado"));

        existente.setProducto(producto);
        existente.setTipo(nuevo.getTipo().toUpperCase());
        existente.setCantidad(nuevo.getCantidad());
        existente.setFecha(nuevo.getFecha());
        existente.setDescripcion(nuevo.getDescripcion());

        // Aplicar el nuevo movimiento
        aplicarMovimiento(
                producto,
                existente.getTipo(),
                existente.getCantidad());

        productoRepository.save(existente.getProducto());
        productoRepository.save(producto);

        return inventarioRepository.save(existente);
    }

    @Transactional
    public void eliminar(Long id) {

        Inventario movimiento = buscarPorId(id);

        // Revertir el efecto del movimiento
        aplicarMovimiento(
                movimiento.getProducto(),
                movimiento.getTipo(),
                -movimiento.getCantidad());

        productoRepository.save(movimiento.getProducto());

        inventarioRepository.deleteById(id);
    }

    private void aplicarMovimiento(
            Producto producto,
            String tipo,
            int cantidad) {

        if (tipo.equals("ENTRADA")) {
            producto.setCantidad(
                    producto.getCantidad() + cantidad);

        } else if (tipo.equals("SALIDA")) {
            int nuevaCantidad =
                    producto.getCantidad() - cantidad;

            if (nuevaCantidad < 0) {
                throw new RuntimeException(
                        "No hay suficiente stock");
            }

            producto.setCantidad(nuevaCantidad);

        } else {
            throw new RuntimeException(
                    "El tipo debe ser ENTRADA o SALIDA");
        }
    }
}