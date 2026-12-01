package com.example.turnoflash_cuentas.Respository;

import com.example.turnoflash_cuentas.Model.Cuentas;
import com.example.turnoflash_cuentas.Model.Cuentas;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CuentaRepository extends JpaRepository<Cuentas, Integer> {
    List<Cuentas> findByTipo(String tipo);
    List<Cuentas> findByIdPedido(Integer idPedido);
}