package com.shopall.shopall_proyecto.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

public class CrearPagoDTO {
    @NotNull
    @DecimalMin("0.0")
    private BigDecimal monto;

    @NotBlank
    private String estado;      // Ej. "EXITOSO", "FALLIDO"

    @NotBlank
    private String tipo;        // Ej. "Tarjeta", "Paypal"

    private String referenciaExterna;

    // Getters y setters
    public BigDecimal getMonto() {
        return monto;
    }

    public void setMonto(BigDecimal monto) {
        this.monto = monto;
    }

    public String getReferenciaExterna() {
        return referenciaExterna;
    }

    public void setReferenciaExterna(String referenciaExterna) {
        this.referenciaExterna = referenciaExterna;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}