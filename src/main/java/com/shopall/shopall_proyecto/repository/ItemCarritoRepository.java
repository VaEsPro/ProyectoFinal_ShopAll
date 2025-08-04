package com.shopall.shopall_proyecto.repository;

import com.shopall.shopall_proyecto.model.ItemCarrito;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ItemCarritoRepository extends JpaRepository<ItemCarrito, Long> {
    // Lista ítems de un carrito
    List<ItemCarrito> findByCarritoId(Long carritoId);
}