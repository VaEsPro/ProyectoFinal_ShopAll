package com.shopall.shopall_proyecto.service;

import com.shopall.shopall_proyecto.exception.ResourceNotFoundException;
import com.shopall.shopall_proyecto.model.Carrito;
import com.shopall.shopall_proyecto.model.ItemCarrito;
import com.shopall.shopall_proyecto.model.Producto;
import com.shopall.shopall_proyecto.repository.CarritoRepository;
import com.shopall.shopall_proyecto.repository.ItemCarritoRepository;
import com.shopall.shopall_proyecto.repository.ProductoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ItemCarritoService {
    private final ItemCarritoRepository itemRepo;
    private final CarritoRepository carritoRepo;
    private final ProductoRepository productoRepo;

    public ItemCarritoService(ItemCarritoRepository itemRepo,
                              CarritoRepository carritoRepo,
                              ProductoRepository productoRepo) {
        this.itemRepo = itemRepo;
        this.carritoRepo = carritoRepo;
        this.productoRepo = productoRepo;
    }

    public ItemCarrito agregarItem(Long carritoId, Long productoId, Integer cantidad) {
        Carrito carrito = carritoRepo.findById(carritoId)
                .orElseThrow(() -> new ResourceNotFoundException("Carrito no encontrado con id " + carritoId));
        Producto producto = productoRepo.findById(productoId)
                .orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado con id " + productoId));
        ItemCarrito item = new ItemCarrito();
        item.setCarrito(carrito);
        item.setProducto(producto);
        item.setCantidad(cantidad);
        item.setPrecioUnitarioSnapshot(producto.getPrecio());
        return itemRepo.save(item);
    }

    public void eliminarItem(Long itemId) {
        if (!itemRepo.existsById(itemId)) {
            throw new ResourceNotFoundException("Item de carrito no encontrado con id " + itemId);
        }
        itemRepo.deleteById(itemId);
    }

    public List<ItemCarrito> listarPorCarrito(Long carritoId) {
        return itemRepo.findByCarritoId(carritoId);
    }
}