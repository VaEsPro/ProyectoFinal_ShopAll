package com.shopall.shopall_proyecto.service;

import com.shopall.shopall_proyecto.exception.ResourceNotFoundException;
import com.shopall.shopall_proyecto.model.Orden;
import com.shopall.shopall_proyecto.model.Usuario;
import com.shopall.shopall_proyecto.model.Direccion;
import com.shopall.shopall_proyecto.repository.OrdenRepository;
import com.shopall.shopall_proyecto.repository.UsuarioRepository;
import com.shopall.shopall_proyecto.repository.DireccionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrdenService {
    private final OrdenRepository ordenRepo;
    private final UsuarioRepository usuarioRepo;
    private final DireccionRepository direccionRepo;

    public OrdenService(OrdenRepository ordenRepo,
                        UsuarioRepository usuarioRepo,
                        DireccionRepository direccionRepo) {
        this.ordenRepo = ordenRepo;
        this.usuarioRepo = usuarioRepo;
        this.direccionRepo = direccionRepo;
    }

    public Orden crearOrden(Orden orden, Long usuarioId, Long direccionId) {
        Usuario usuario = usuarioRepo.findById(usuarioId)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado con id " + usuarioId));
        Direccion direccion = direccionRepo.findById(direccionId)
                .orElseThrow(() -> new ResourceNotFoundException("Dirección no encontrada con id " + direccionId));
        orden.setUsuario(usuario);
        orden.setDireccionEnvio(direccion);
        return ordenRepo.save(orden);
    }

    public Orden obtenerPorId(Long id) {
        return ordenRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Orden no encontrada con id " + id));
    }

    public List<Orden> listarPorUsuario(Long usuarioId) {
        return ordenRepo.findByUsuarioId(usuarioId);
    }
}