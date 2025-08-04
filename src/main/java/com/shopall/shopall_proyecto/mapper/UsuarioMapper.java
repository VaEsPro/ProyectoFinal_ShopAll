package com.shopall.shopall_proyecto.mapper;

import com.shopall.shopall_proyecto.dto.CrearUsuarioDTO;
import com.shopall.shopall_proyecto.model.Usuario;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UsuarioMapper {

    // Entidad → DTO de respuesta (puedes crear UsuarioDTO si aún no existe)
    // @Mapping(target = "password", ignore = true) // si tienes UsuarioDTO sin campo password
    // UsuarioDTO toDto(Usuario usuario);

    // DTO de creación → Entidad
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "activo", ignore = true)
    @Mapping(target = "fechaCreacion", ignore = true)
    Usuario toEntity(CrearUsuarioDTO dto);
}