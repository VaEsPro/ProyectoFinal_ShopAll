package com.shopall.shopall_proyecto.mapper;

import com.shopall.shopall_proyecto.dto.CrearOrdenDTO;
import com.shopall.shopall_proyecto.dto.OrdenDTO;
import com.shopall.shopall_proyecto.model.Orden;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface OrdenMapper {

    // Entidad → DTO
    @Mapping(source = "usuario.id", target = "usuarioId")
    @Mapping(source = "direccionEnvio.id", target = "direccionEnvioId")
    OrdenDTO toDto(Orden orden);

    // DTO de creación → Entidad (usuario y dirección se asignan en el service)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "usuario", ignore = true)
    @Mapping(target = "direccionEnvio", ignore = true)
    @Mapping(target = "fechaCreacion", ignore = true)
    Orden toEntity(CrearOrdenDTO dto);
}