package com.shopall.shopall_proyecto.mapper;

import com.shopall.shopall_proyecto.dto.CrearDireccionDTO;
import com.shopall.shopall_proyecto.dto.DireccionDTO;
import com.shopall.shopall_proyecto.model.Direccion;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface DireccionMapper {

    // Entidad → DTO
    @Mapping(source = "usuario.id", target = "usuarioId")
    DireccionDTO toDto(Direccion direccion);

    // DTO de creación → Entidad (usuario se asigna en el service)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "usuario", ignore = true)
    Direccion toEntity(CrearDireccionDTO dto);
}