package com.shopall.shopall_proyecto.controller;

import com.shopall.shopall_proyecto.model.DetalleOrden;
import com.shopall.shopall_proyecto.service.DetalleOrdenService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/detalles")
public class DetalleOrdenController {
    private final DetalleOrdenService detalleService;

    public DetalleOrdenController(DetalleOrdenService detalleService) {
        this.detalleService = detalleService;
    }

    @PostMapping("/orden/{ordenId}")
    public ResponseEntity<DetalleOrden> agregarDetalle(
            @PathVariable Long ordenId,
            @RequestParam Long productoId,
            @RequestParam Integer cantidad) {
        DetalleOrden creado = detalleService.agregarDetalle(ordenId, productoId, cantidad);
        return ResponseEntity.ok(creado);
    }

    @GetMapping("/orden/{ordenId}")
    public ResponseEntity<List<DetalleOrden>> listarPorOrden(@PathVariable Long ordenId) {
        return ResponseEntity.ok(detalleService.listarPorOrden(ordenId));
    }
}