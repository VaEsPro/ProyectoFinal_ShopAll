package com.shopall.shopall_proyecto.repository;

import com.shopall.shopall_proyecto.model.Direccion;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface DireccionRepository extends JpaRepository<Direccion, Long> {
    // Lista direcciones de un usuario
    List<Direccion> findByUsuarioId(Long usuarioId);
}