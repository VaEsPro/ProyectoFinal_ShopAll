package com.shopall.shopall_proyecto.repository;

import com.shopall.shopall_proyecto.model.Pago;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PagoRepository extends JpaRepository<Pago, Long> {
    // Lista pagos de una orden
    List<Pago> findByOrdenId(Long ordenId);
}