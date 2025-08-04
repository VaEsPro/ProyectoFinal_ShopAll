package com.shopall.shopall_proyecto.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class OrdenDTO {
    private Long id;
    private BigDecimal total;
    private String estado;
    private String metodoPago;
    private LocalDateTime fechaCreacion;
    private Long usuarioId;
    private Long direccionEnvioId;

    // Getters y setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public BigDecimal getTotal() { return total; }
    public void setTotal(BigDecimal total) { this.total = total; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public String getMetodoPago() { return metodoPago; }
    public void setMetodoPago(String metodoPago) { this.metodoPago = metodoPago; }

    public LocalDateTime getFechaCreacion() { return fechaCreacion; }
    public void setFechaCreacion(LocalDateTime fechaCreacion) { this.fechaCreacion = fechaCreacion; }

    public Long getUsuarioId() { return usuarioId; }
    public void setUsuarioId(Long usuarioId) { this.usuarioId = usuarioId; }

    public Long getDireccionEnvioId() { return direccionEnvioId; }
    public void setDireccionEnvioId(Long direccionEnvioId) { this.direccionEnvioId = direccionEnvioId; }
}