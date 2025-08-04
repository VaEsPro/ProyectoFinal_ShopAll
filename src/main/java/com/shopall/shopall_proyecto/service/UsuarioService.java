package com.shopall.shopall_proyecto.service;

import com.shopall.shopall_proyecto.dto.CrearUsuarioDTO;
import com.shopall.shopall_proyecto.exception.ResourceAlreadyExistsException;
import com.shopall.shopall_proyecto.exception.ResourceNotFoundException;
import com.shopall.shopall_proyecto.model.Usuario;
import com.shopall.shopall_proyecto.repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioService {
    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(UsuarioRepository usuarioRepository,
                          PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public Usuario crearUsuario(CrearUsuarioDTO dto) {
        if (usuarioRepository.findByEmail(dto.getEmail()).isPresent()) {
            throw new ResourceAlreadyExistsException("Email ya registrado");
        }
        Usuario u = new Usuario();
        u.setNombre(dto.getNombre());
        u.setEmail(dto.getEmail());
        u.setPassword(passwordEncoder.encode(dto.getPassword()));
        u.setRol(dto.getRol());
        u.setActivo(true);
        return usuarioRepository.save(u);
    }

    public Usuario obtenerPorId(Long id) {
        return usuarioRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado con id " + id));
    }

    public List<Usuario> listarTodos() {
        return usuarioRepository.findAll();
    }
}