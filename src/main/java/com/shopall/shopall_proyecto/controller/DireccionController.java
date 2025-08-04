package com.shopall.shopall_proyecto.controller;

import com.shopall.shopall_proyecto.dto.CrearDireccionDTO;
import com.shopall.shopall_proyecto.dto.DireccionDTO;
import com.shopall.shopall_proyecto.mapper.DireccionMapper;
import com.shopall.shopall_proyecto.model.Direccion;
import com.shopall.shopall_proyecto.service.DireccionService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/direcciones")
public class DireccionController {

    private final DireccionService direccionService;
    private final DireccionMapper direccionMapper;  // <—

    public DireccionController(DireccionService direccionService,
                               DireccionMapper direccionMapper) {
        this.direccionService = direccionService;
        this.direccionMapper = direccionMapper;
    }

    @PostMapping("/usuario/{usuarioId}")
    public ResponseEntity<DireccionDTO> crearDireccion(
            @PathVariable Long usuarioId,
            @Valid @RequestBody CrearDireccionDTO dto) {

        Direccion entidad = direccionMapper.toEntity(dto);
        Direccion guardada = direccionService.crearDireccion(entidad, usuarioId);
        return ResponseEntity.ok(direccionMapper.toDto(guardada));
    }

    @GetMapping("/{id}")
    public ResponseEntity<DireccionDTO> obtenerDireccion(@PathVariable Long id) {
        return ResponseEntity.ok(direccionMapper.toDto(
                direccionService.obtenerPorId(id)
        ));
    }

    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<List<DireccionDTO>> listarPorUsuario(@PathVariable Long usuarioId) {
        var lista = direccionService.listarPorUsuario(usuarioId);
        var dtos = lista.stream()
                .map(direccionMapper::toDto)
                .toList();
        return ResponseEntity.ok(dtos);
    }
}