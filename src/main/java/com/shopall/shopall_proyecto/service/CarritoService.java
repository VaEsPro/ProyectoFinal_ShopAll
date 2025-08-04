package com.shopall.shopall_proyecto.service;

import com.shopall.shopall_proyecto.exception.ResourceNotFoundException;
import com.shopall.shopall_proyecto.model.Carrito;
import com.shopall.shopall_proyecto.model.Usuario;
import com.shopall.shopall_proyecto.repository.CarritoRepository;
import com.shopall.shopall_proyecto.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class CarritoService {
    private final CarritoRepository carritoRepo;
    private final UsuarioRepository usuarioRepo;

    public CarritoService(CarritoRepository carritoRepo, UsuarioRepository usuarioRepo) {
        this.carritoRepo = carritoRepo;
        this.usuarioRepo = usuarioRepo;
    }

    public Carrito crearCarrito(Long usuarioId) {
        Usuario usuario = usuarioRepo.findById(usuarioId)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado con id " + usuarioId));
        Carrito c = new Carrito();
        c.setUsuario(usuario);
        c.setActivo(true);
        c.setFechaCreacion(LocalDateTime.now());
        return carritoRepo.save(c);
    }

    public Carrito obtenerPorId(Long id) {
        return carritoRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Carrito no encontrado con id " + id));
    }

    public List<Carrito> listarPorUsuario(Long usuarioId) {
        return carritoRepo.findByUsuarioId(usuarioId);
    }
}