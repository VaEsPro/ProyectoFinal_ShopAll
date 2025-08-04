package com.shopall.shopall_proyecto.repository;

import com.shopall.shopall_proyecto.model.Orden;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface OrdenRepository extends JpaRepository<Orden, Long> {
    // Lista órdenes de un usuario
    List<Orden> findByUsuarioId(Long usuarioId);
}