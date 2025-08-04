package com.shopall.shopall_proyecto.controller;

import com.shopall.shopall_proyecto.dto.CrearProductoDTO;
import com.shopall.shopall_proyecto.model.Producto;
import com.shopall.shopall_proyecto.service.ProductoService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {
    private final ProductoService service;

    public ProductoController(ProductoService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Producto> crear(@Valid @RequestBody CrearProductoDTO dto) {
        Producto creado = service.crearProducto(dto);
        return ResponseEntity.ok(creado);
    }

    @GetMapping("/buscar")
    public ResponseEntity<Page<Producto>> buscar(
            @RequestParam String q,
            Pageable pageable) {
        return ResponseEntity.ok(service.buscarPorNombre(q, pageable));
    }

    @GetMapping("/categoria/{id}")
    public ResponseEntity<Page<Producto>> porCategoria(
            @PathVariable Long id,
            Pageable pageable) {
        return ResponseEntity.ok(service.listarPorCategoria(id, pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Producto> obtener(@PathVariable Long id) {
        return ResponseEntity.ok(service.obtenerPorId(id));
    }
}