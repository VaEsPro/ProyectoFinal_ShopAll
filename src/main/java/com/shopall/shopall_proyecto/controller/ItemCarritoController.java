package com.shopall.shopall_proyecto.controller;

import com.shopall.shopall_proyecto.model.ItemCarrito;
import com.shopall.shopall_proyecto.service.ItemCarritoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/items")
public class ItemCarritoController {
    private final ItemCarritoService itemService;

    public ItemCarritoController(ItemCarritoService itemService) {
        this.itemService = itemService;
    }

    @PostMapping("/carrito/{carritoId}")
    public ResponseEntity<ItemCarrito> agregarItem(
            @PathVariable Long carritoId,
            @RequestParam Long productoId,
            @RequestParam Integer cantidad) {
        ItemCarrito creado = itemService.agregarItem(carritoId, productoId, cantidad);
        return ResponseEntity.ok(creado);
    }

    @GetMapping("/carrito/{carritoId}")
    public ResponseEntity<List<ItemCarrito>> listarItems(
            @PathVariable Long carritoId) {
        return ResponseEntity.ok(itemService.listarPorCarrito(carritoId));
    }

    @DeleteMapping("/{itemId}")
    public ResponseEntity<Void> eliminarItem(@PathVariable Long itemId) {
        itemService.eliminarItem(itemId);
        return ResponseEntity.noContent().build();
    }
}