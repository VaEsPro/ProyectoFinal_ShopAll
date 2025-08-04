package com.shopall.shopall_proyecto.dto;

import jakarta.validation.constraints.NotNull;

public class CrearCarritoDTO {
    @NotNull
    private Long usuarioId;

    // Getters y setters
    public Long getUsuarioId() {
        return usuarioId;
    }

    public void setUsuarioId(Long usuarioId) {
        this.usuarioId = usuarioId;
    }
}