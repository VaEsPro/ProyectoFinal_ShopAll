package com.shopall.shopall_proyecto.service;

import com.shopall.shopall_proyecto.exception.ResourceNotFoundException;
import com.shopall.shopall_proyecto.model.Producto;
import com.shopall.shopall_proyecto.model.Resenia;
import com.shopall.shopall_proyecto.model.Usuario;
import com.shopall.shopall_proyecto.repository.ProductoRepository;
import com.shopall.shopall_proyecto.repository.ReseniaRepository;
import com.shopall.shopall_proyecto.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReseniaService {
    private final ReseniaRepository resRepo;
    private final UsuarioRepository usuarioRepo;
    private final ProductoRepository productoRepo;

    public ReseniaService(ReseniaRepository resRepo,
                          UsuarioRepository usuarioRepo,
                          ProductoRepository productoRepo) {
        this.resRepo = resRepo;
        this.usuarioRepo = usuarioRepo;
        this.productoRepo = productoRepo;
    }

    public Resenia crearResenia(Resenia resenia, Long usuarioId, Long productoId) {
        Usuario usuario = usuarioRepo.findById(usuarioId)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado con id " + usuarioId));
        Producto producto = productoRepo.findById(productoId)
                .orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado con id " + productoId));
        resenia.setUsuario(usuario);
        resenia.setProducto(producto);
        return resRepo.save(resenia);
    }

    public List<Resenia> listarPorProducto(Long productoId) {
        return resRepo.findByProductoId(productoId);
    }
}