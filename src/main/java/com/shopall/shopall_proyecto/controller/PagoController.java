package com.shopall.shopall_proyecto.controller;

import com.shopall.shopall_proyecto.dto.CrearPagoDTO;
import com.shopall.shopall_proyecto.dto.PagoDTO;
import com.shopall.shopall_proyecto.model.Pago;
import com.shopall.shopall_proyecto.service.PagoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/pagos")
public class PagoController {

    private final PagoService pagoService;

    // Constructor para inyectar el servicio
    public PagoController(PagoService pagoService) {
        this.pagoService = pagoService;
    }

    @PostMapping("/orden/{ordenId}")
    public ResponseEntity<PagoDTO> crearPago(
            @PathVariable Long ordenId,
            @Valid @RequestBody CrearPagoDTO dto) {

        // DTO → entidad
        Pago p = new Pago();
        p.setMonto(dto.getMonto());
        p.setEstado(dto.getEstado());
        p.setTipo(dto.getTipo());
        p.setReferenciaExterna(dto.getReferenciaExterna());

        Pago guardado = pagoService.crearPago(p, ordenId);

        // Entidad → DTO
        return ResponseEntity.ok(mapToDto(guardado));
    }

    @GetMapping("/{id}")
    public ResponseEntity<PagoDTO> obtenerPago(@PathVariable Long id) {
        Pago p = pagoService.obtenerPorId(id);
        return ResponseEntity.ok(mapToDto(p));
    }

    @GetMapping("/orden/{ordenId}")
    public ResponseEntity<List<PagoDTO>> listarPorOrden(@PathVariable Long ordenId) {
        List<Pago> lista = pagoService.listarPorOrden(ordenId);
        List<PagoDTO> dtos = lista.stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    // Helper para mapear Pago → PagoDTO
    private PagoDTO mapToDto(Pago p) {
        PagoDTO dto = new PagoDTO();
        dto.setId(p.getId());
        dto.setMonto(p.getMonto());
        dto.setEstado(p.getEstado());
        dto.setTipo(p.getTipo());
        dto.setReferenciaExterna(p.getReferenciaExterna());
        dto.setFecha(p.getFecha());
        dto.setOrdenId(p.getOrden().getId());
        return dto;
    }
}