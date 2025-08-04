package com.shopall.shopall_proyecto.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

public class CrearOrdenDTO {
    @NotNull
    @DecimalMin("0.0")
    private BigDecimal total;

    @NotBlank
    private String estado;      // Ej. "PENDIENTE", "PAGADO"

    @NotBlank
    private String metodoPago;  // Ej. "Tarjeta", "Paypal"

    // Getters y setters
    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }

    public String getMetodoPago() {
        return metodoPago;
    }

    public void setMetodoPago(String metodoPago) {
        this.metodoPago = metodoPago;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}