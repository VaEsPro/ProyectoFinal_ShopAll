package com.shopall.shopall_proyecto.repository;

import com.shopall.shopall_proyecto.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
}
