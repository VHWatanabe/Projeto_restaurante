package com.projeto.restaurante.restaurante.infrastructure.repository;

import com.projeto.restaurante.restaurante.domain.*;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
    boolean existsByNomeIgnoreCase(String nome);
}