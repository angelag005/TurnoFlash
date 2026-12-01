package com.example.turnoflash_cuentas.Service;

import com.example.turnoflash_cuentas.Model.Cuentas;
import com.example.turnoflash_cuentas.Respository.CuentaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CuentaService {

    private final CuentaRepository cuentaRepository;

    public CuentaService(CuentaRepository cuentaRepository) {
        this.cuentaRepository = cuentaRepository;
    }

    // Registrar o guardar una cuenta / movimiento
    public Cuentas guardar(Cuentas cuenta) {
        return cuentaRepository.save(cuenta);
    }

    // Listar todas las cuentas
    public List<Cuentas> listarTodas() {
        return cuentaRepository.findAll();
    }

    // Buscar por ID
    public Cuentas obtenerPorId(Integer id) {
        return cuentaRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Cuenta no encontrada con ID: " + id));
    }

    // Filtrar por tipo (ej: INGRESO o EGRESO)
    public List<Cuentas> buscarPorTipo(String tipo) {
        return cuentaRepository.findByTipo(tipo);
    }

    // Filtrar por pedido asociado
    public List<Cuentas> buscarPorPedido(Integer idPedido) {
        return cuentaRepository.findByIdPedido(idPedido);
    }

    // Actualizar una cuenta
    public Cuentas actualizar(Integer id, Cuentas datosActualizados) {
        Cuentas cuentaExistente = obtenerPorId(id);

        if (datosActualizados.getTipo() != null) {
            cuentaExistente.setTipo(datosActualizados.getTipo());
        }
        if (datosActualizados.getConcepto() != null) {
            cuentaExistente.setConcepto(datosActualizados.getConcepto());
        }
        if (datosActualizados.getValor() != null) {
            cuentaExistente.setValor(datosActualizados.getValor());
        }
        if (datosActualizados.getFecha() != null) {
            cuentaExistente.setFecha(datosActualizados.getFecha());
        }
        if (datosActualizados.getIdPedido() != null) {
            cuentaExistente.setIdPedido(datosActualizados.getIdPedido());
        }

        return cuentaRepository.save(cuentaExistente);
    }

    // Eliminar cuenta por ID
    public void eliminar(Integer id) {
        if (!cuentaRepository.existsById(id)) {
            throw new IllegalArgumentException("No existe la cuenta con ID: " + id);
        }
        cuentaRepository.deleteById(id);
    }
}