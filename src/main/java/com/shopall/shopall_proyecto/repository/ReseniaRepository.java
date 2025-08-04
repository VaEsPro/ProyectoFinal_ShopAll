package com.shopall.shopall_proyecto.repository;

import com.shopall.shopall_proyecto.model.Resenia;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ReseniaRepository extends JpaRepository<Resenia, Long> {
    // Lista reseñas de un producto
    List<Resenia> findByProductoId(Long productoId);
}