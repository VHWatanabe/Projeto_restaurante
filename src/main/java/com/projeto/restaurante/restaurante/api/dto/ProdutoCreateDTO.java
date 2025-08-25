package com.projeto.restaurante.restaurante.api.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public record ProdutoCreateDTO(
        @NotBlank String nome,
        String descricao,
        @NotNull @Positive BigDecimal preco,
        @NotNull Long categoriaId,
        Boolean disponivel
) {}
