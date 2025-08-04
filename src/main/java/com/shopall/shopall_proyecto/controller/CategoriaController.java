package com.shopall.shopall_proyecto.controller;

import com.shopall.shopall_proyecto.dto.CrearCategoriaDTO;
import com.shopall.shopall_proyecto.model.Categoria;
import com.shopall.shopall_proyecto.service.CategoriaService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/categorias")
public class CategoriaController {
    private final CategoriaService service;

    public CategoriaController(CategoriaService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Categoria> crear(@Valid @RequestBody CrearCategoriaDTO dto) {
        Categoria creado = service.crearCategoria(dto);
        return ResponseEntity.ok(creado);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Categoria> obtener(@PathVariable Long id) {
        return ResponseEntity.ok(service.obtenerPorId(id));
    }
}
