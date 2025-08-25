package com.projeto.restaurante.restaurante.infrastructure.repository;

import com.projeto.restaurante.restaurante.domain.*;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
    List<Produto> findByDisponivelTrue();
}