package com.shopall.shopall_proyecto.service;

import com.shopall.shopall_proyecto.dto.CrearCategoriaDTO;
import com.shopall.shopall_proyecto.model.Categoria;
import com.shopall.shopall_proyecto.repository.CategoriaRepository;
import com.shopall.shopall_proyecto.exception.ResourceAlreadyExistsException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoriaService {
    private final CategoriaRepository repo;

    public CategoriaService(CategoriaRepository repo) {
        this.repo = repo;
    }

    public Categoria crearCategoria(CrearCategoriaDTO dto) {
        // opcional: verificar si ya existe por nombre (normalizar mayúsculas)
        List<Categoria> existentes = repo.findAll();
        for (Categoria c : existentes) {
            if (c.getNombre().equalsIgnoreCase(dto.getNombre())) {
                throw new ResourceAlreadyExistsException("Categoría con ese nombre ya existe");
            }
        }
        Categoria c = new Categoria();
        c.setNombre(dto.getNombre());
        c.setDescripcion(dto.getDescripcion());
        return repo.save(c);
    }

    public Categoria obtenerPorId(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new com.shopall.shopall_proyecto.exception.ResourceNotFoundException("Categoría no encontrada"));
    }
}