package com.projeto.restaurante.restaurante.api.dto;

import java.math.BigDecimal;

public record ProdutoDTO(
        Long id,
        String nome,
        String descricao,
        BigDecimal preco,
        Long categoriaId,
        String categoriaNome,
        boolean disponivel
) {}
