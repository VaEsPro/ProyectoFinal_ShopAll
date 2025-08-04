package com.shopall.shopall_proyecto.mapper;

import com.shopall.shopall_proyecto.dto.CrearProductoDTO;
import com.shopall.shopall_proyecto.dto.ProductoDTO;
import com.shopall.shopall_proyecto.model.Producto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ProductoMapper {

    // Entidad → DTO
    @Mapping(source = "categoria.id", target = "categoriaId")
    @Mapping(source = "vendedor.id", target = "vendedorId")
    ProductoDTO toDto(Producto producto);

    // DTO de creación → Entidad
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "categoria", ignore = true)
    @Mapping(target = "vendedor", ignore = true)
    @Mapping(target = "activo", ignore = true)
    @Mapping(target = "fechaCreacion", ignore = true)
    Producto toEntity(CrearProductoDTO dto);
}