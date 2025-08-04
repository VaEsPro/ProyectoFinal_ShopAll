package com.shopall.shopall_proyecto.service;

import com.shopall.shopall_proyecto.exception.ResourceNotFoundException;
import com.shopall.shopall_proyecto.model.DetalleOrden;
import com.shopall.shopall_proyecto.model.Orden;
import com.shopall.shopall_proyecto.model.Producto;
import com.shopall.shopall_proyecto.repository.DetalleOrdenRepository;
import com.shopall.shopall_proyecto.repository.OrdenRepository;
import com.shopall.shopall_proyecto.repository.ProductoRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class DetalleOrdenService {
    private final DetalleOrdenRepository detalleRepo;
    private final OrdenRepository ordenRepo;
    private final ProductoRepository productoRepo;

    public DetalleOrdenService(DetalleOrdenRepository detalleRepo,
                               OrdenRepository ordenRepo,
                               ProductoRepository productoRepo) {
        this.detalleRepo = detalleRepo;
        this.ordenRepo = ordenRepo;
        this.productoRepo = productoRepo;
    }

    public DetalleOrden agregarDetalle(Long ordenId, Long productoId, Integer cantidad) {
        Orden orden = ordenRepo.findById(ordenId)
                .orElseThrow(() -> new ResourceNotFoundException("Orden no encontrada con id " + ordenId));
        Producto producto = productoRepo.findById(productoId)
                .orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado con id " + productoId));
        DetalleOrden det = new DetalleOrden();
        det.setOrden(orden);
        det.setProducto(producto);
        det.setCantidad(cantidad);
        det.setPrecioUnitario(producto.getPrecio());
        det.setSubtotal(producto.getPrecio().multiply(BigDecimal.valueOf(cantidad)));
        return detalleRepo.save(det);
    }

    public List<DetalleOrden> listarPorOrden(Long ordenId) {
        return detalleRepo.findByOrdenId(ordenId);
    }
}