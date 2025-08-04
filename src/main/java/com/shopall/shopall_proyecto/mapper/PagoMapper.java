package com.shopall.shopall_proyecto.mapper;

import com.shopall.shopall_proyecto.dto.CrearPagoDTO;
import com.shopall.shopall_proyecto.dto.PagoDTO;
import com.shopall.shopall_proyecto.model.Pago;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface PagoMapper {

    // Entidad → DTO
    @Mapping(source = "orden.id", target = "ordenId")
    PagoDTO toDto(Pago pago);

    // DTO de creación → Entidad
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "orden", ignore = true)
    @Mapping(target = "fecha", ignore = true)
    Pago toEntity(CrearPagoDTO dto);
}