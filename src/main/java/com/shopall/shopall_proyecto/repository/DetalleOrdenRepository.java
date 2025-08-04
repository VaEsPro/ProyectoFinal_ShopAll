package com.shopall.shopall_proyecto.repository;

import com.shopall.shopall_proyecto.model.DetalleOrden;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface DetalleOrdenRepository extends JpaRepository<DetalleOrden, Long> {
    // Lista detalles de una orden
    List<DetalleOrden> findByOrdenId(Long ordenId);
}