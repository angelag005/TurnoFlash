package com.turnoflash.demo.repository;


import com.turnoflash.demo.model.Cuentas;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CuentaRepository extends JpaRepository<Cuentas, Integer> {
    List<Cuentas> findByTipo(String tipo);
    List<Cuentas> findByIdPedido(Integer idPedido);
}