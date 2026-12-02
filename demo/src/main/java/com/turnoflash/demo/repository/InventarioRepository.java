package com.turnoflash.demo.repository;

import com.turnoflash.demo.model.Inventario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InventarioRepository
        extends JpaRepository<Inventario, Long> {
}