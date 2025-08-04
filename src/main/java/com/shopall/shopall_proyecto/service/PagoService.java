package com.shopall.shopall_proyecto.service;

import com.shopall.shopall_proyecto.exception.ResourceNotFoundException;
import com.shopall.shopall_proyecto.model.Orden;
import com.shopall.shopall_proyecto.model.Pago;
import com.shopall.shopall_proyecto.repository.OrdenRepository;
import com.shopall.shopall_proyecto.repository.PagoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PagoService {
    private final PagoRepository pagoRepo;
    private final OrdenRepository ordenRepo;

    public PagoService(PagoRepository pagoRepo, OrdenRepository ordenRepo) {
        this.pagoRepo = pagoRepo;
        this.ordenRepo = ordenRepo;
    }

    public Pago crearPago(Pago pago, Long ordenId) {
        Orden orden = ordenRepo.findById(ordenId)
                .orElseThrow(() -> new ResourceNotFoundException("Orden no encontrada con id " + ordenId));
        pago.setOrden(orden);
        return pagoRepo.save(pago);
    }

    public Pago obtenerPorId(Long id) {
        return pagoRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Pago no encontrado con id " + id));
    }

    public List<Pago> listarPorOrden(Long ordenId) {
        return pagoRepo.findByOrdenId(ordenId);
    }
}