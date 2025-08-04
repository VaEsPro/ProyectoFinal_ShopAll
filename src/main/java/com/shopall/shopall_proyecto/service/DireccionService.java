package com.shopall.shopall_proyecto.service;

import com.shopall.shopall_proyecto.exception.ResourceNotFoundException;
import com.shopall.shopall_proyecto.model.Direccion;
import com.shopall.shopall_proyecto.model.Usuario;
import com.shopall.shopall_proyecto.repository.DireccionRepository;
import com.shopall.shopall_proyecto.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DireccionService {
    private final DireccionRepository direccionRepo;
    private final UsuarioRepository usuarioRepo;

    public DireccionService(DireccionRepository direccionRepo,
                            UsuarioRepository usuarioRepo) {
        this.direccionRepo = direccionRepo;
        this.usuarioRepo = usuarioRepo;
    }

    public Direccion crearDireccion(Direccion dir, Long usuarioId) {
        Usuario usuario = usuarioRepo.findById(usuarioId)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado con id " + usuarioId));
        dir.setUsuario(usuario);
        return direccionRepo.save(dir);
    }

    public Direccion obtenerPorId(Long id) {
        return direccionRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Dirección no encontrada con id " + id));
    }

    public List<Direccion> listarPorUsuario(Long usuarioId) {
        return direccionRepo.findByUsuarioId(usuarioId);
    }
}