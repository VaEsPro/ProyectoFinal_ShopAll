package com.shopall.shopall_proyecto.controller;

import com.shopall.shopall_proyecto.dto.CrearReseniaDTO;
import com.shopall.shopall_proyecto.dto.ReseniaDTO;
import com.shopall.shopall_proyecto.model.Resenia;
import com.shopall.shopall_proyecto.service.ReseniaService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/resenias")
public class ReseniaController {

    private final ReseniaService reseniaService;

    // Constructor para inyectar el servicio
    public ReseniaController(ReseniaService reseniaService) {
        this.reseniaService = reseniaService;
    }

    @PostMapping("/usuario/{usuarioId}/producto/{productoId}")
    public ResponseEntity<ReseniaDTO> crearResenia(
            @PathVariable Long usuarioId,
            @PathVariable Long productoId,
            @Valid @RequestBody CrearReseniaDTO dto) {

        // DTO → entidad
        Resenia r = new Resenia();
        r.setCalificacion(dto.getCalificacion());
        r.setComentario(dto.getComentario());

        // Llamada al servicio
        Resenia guardada = reseniaService.crearResenia(r, usuarioId, productoId);

        // Entidad → DTO
        return ResponseEntity.ok(mapToDto(guardada));
    }

    @GetMapping("/producto/{productoId}")
    public ResponseEntity<List<ReseniaDTO>> listarPorProducto(@PathVariable Long productoId) {
        List<Resenia> lista = reseniaService.listarPorProducto(productoId);
        List<ReseniaDTO> dtos = lista.stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    // Helper para mapear Resenia → ReseniaDTO
    private ReseniaDTO mapToDto(Resenia r) {
        ReseniaDTO dto = new ReseniaDTO();
        dto.setId(r.getId());
        dto.setCalificacion(r.getCalificacion());
        dto.setComentario(r.getComentario());
        dto.setFecha(r.getFecha());
        dto.setUsuarioId(r.getUsuario().getId());
        dto.setProductoId(r.getProducto().getId());
        return dto;
    }
}