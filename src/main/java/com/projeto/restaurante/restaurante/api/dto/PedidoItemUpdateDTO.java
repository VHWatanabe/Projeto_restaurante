package com.projeto.restaurante.restaurante.api.dto;

import jakarta.validation.constraints.*;

public record PedidoItemUpdateDTO(
        @NotNull @Positive Integer quantidade
) {}
