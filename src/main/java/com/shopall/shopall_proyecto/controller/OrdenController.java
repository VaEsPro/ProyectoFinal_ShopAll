package com.shopall.shopall_proyecto.controller;

import com.shopall.shopall_proyecto.dto.CrearOrdenDTO;
import com.shopall.shopall_proyecto.dto.OrdenDTO;
import com.shopall.shopall_proyecto.mapper.OrdenMapper;
import com.shopall.shopall_proyecto.model.Orden;
import com.shopall.shopall_proyecto.service.OrdenService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/ordenes")
public class OrdenController {

    private final OrdenService ordenService;
    private final OrdenMapper ordenMapper;  // <—

    public OrdenController(OrdenService ordenService, OrdenMapper ordenMapper) {
        this.ordenService = ordenService;
        this.ordenMapper = ordenMapper;
    }

    @PostMapping("/usuario/{usuarioId}/direccion/{direccionId}")
    public ResponseEntity<OrdenDTO> crearOrden(
            @PathVariable Long usuarioId,
            @PathVariable Long direccionId,
            @Valid @RequestBody CrearOrdenDTO dto) {

        Orden entidad = ordenMapper.toEntity(dto);
        Orden guardada = ordenService.crearOrden(entidad, usuarioId, direccionId);
        return ResponseEntity.ok(ordenMapper.toDto(guardada));
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrdenDTO> obtenerOrden(@PathVariable Long id) {
        return ResponseEntity.ok(
                ordenMapper.toDto(ordenService.obtenerPorId(id))
        );
    }

    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<List<OrdenDTO>> listarPorUsuario(@PathVariable Long usuarioId) {
        var lista = ordenService.listarPorUsuario(usuarioId);
        var dtos = lista.stream()
                .map(ordenMapper::toDto)
                .toList();
        return ResponseEntity.ok(dtos);
    }
}