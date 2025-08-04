package com.shopall.shopall_proyecto.repository;

import com.shopall.shopall_proyecto.model.Carrito;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CarritoRepository extends JpaRepository<Carrito, Long> {
    // Lista todos los carritos activos de un usuario
    List<Carrito> findByUsuarioId(Long usuarioId);
}