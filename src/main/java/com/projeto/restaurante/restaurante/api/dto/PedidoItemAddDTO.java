package com.projeto.restaurante.restaurante.api.dto;

import jakarta.validation.constraints.*;

public record PedidoItemAddDTO(
        @NotNull Long produtoId,
        @NotNull @Positive Integer quantidade
) {}
