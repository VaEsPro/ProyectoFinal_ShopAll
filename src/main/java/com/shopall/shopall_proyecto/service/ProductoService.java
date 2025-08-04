package com.shopall.shopall_proyecto.service;

import com.shopall.shopall_proyecto.dto.CrearProductoDTO;
import com.shopall.shopall_proyecto.model.Categoria;
import com.shopall.shopall_proyecto.model.Producto;
import com.shopall.shopall_proyecto.model.Usuario;
import com.shopall.shopall_proyecto.repository.CategoriaRepository;
import com.shopall.shopall_proyecto.repository.ProductoRepository;
import com.shopall.shopall_proyecto.repository.UsuarioRepository;
import com.shopall.shopall_proyecto.exception.ResourceNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class ProductoService {
    private final ProductoRepository productoRepo;
    private final CategoriaRepository categoriaRepo;
    private final UsuarioRepository usuarioRepo;

    public ProductoService(ProductoRepository productoRepo,
                           CategoriaRepository categoriaRepo,
                           UsuarioRepository usuarioRepo) {
        this.productoRepo = productoRepo;
        this.categoriaRepo = categoriaRepo;
        this.usuarioRepo = usuarioRepo;
    }

    public Producto crearProducto(CrearProductoDTO dto) {
        Categoria categoria = categoriaRepo.findById(dto.getCategoriaId())
                .orElseThrow(() -> new ResourceNotFoundException("Categoría no encontrada"));

        Usuario vendedor = usuarioRepo.findById(dto.getVendedorId())
                .orElseThrow(() -> new ResourceNotFoundException("Vendedor no encontrado"));

        Producto p = new Producto();
        p.setNombre(dto.getNombre());
        p.setDescripcion(dto.getDescripcion());
        p.setPrecio(dto.getPrecio());
        p.setCategoria(categoria);
        p.setVendedor(vendedor);
        p.setActivo(true);
        return productoRepo.save(p);
    }

    public Page<Producto> buscarPorNombre(String termino, Pageable pageable) {
        return productoRepo.findByNombreContainingIgnoreCase(termino, pageable);
    }

    public Page<Producto> listarPorCategoria(Long categoriaId, Pageable pageable) {
        return productoRepo.findByCategoriaId(categoriaId, pageable);
    }

    public Producto obtenerPorId(Long id) {
        return productoRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado"));
    }
}
