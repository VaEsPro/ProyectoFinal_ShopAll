package com.shopall.shopall_proyecto.mapper;

import com.shopall.shopall_proyecto.dto.CrearReseniaDTO;
import com.shopall.shopall_proyecto.dto.ReseniaDTO;
import com.shopall.shopall_proyecto.model.Resenia;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ReseniaMapper {

    // Entidad → DTO
    @Mapping(source = "usuario.id", target = "usuarioId")
    @Mapping(source = "producto.id", target = "productoId")
    ReseniaDTO toDto(Resenia resenia);

    // DTO de creación → Entidad
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "usuario", ignore = true)
    @Mapping(target = "producto", ignore = true)
    @Mapping(target = "fecha", ignore = true)
    Resenia toEntity(CrearReseniaDTO dto);
}