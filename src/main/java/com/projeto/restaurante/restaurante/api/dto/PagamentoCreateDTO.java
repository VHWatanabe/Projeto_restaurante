package com.projeto.restaurante.restaurante.api.dto;

import com.projeto.restaurante.restaurante.domain.enums.MetodoPagamento;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public record PagamentoCreateDTO(
        @NotNull @Positive BigDecimal valor,
        @NotNull MetodoPagamento metodo
) {}
