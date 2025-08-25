package com.projeto.restaurante.restaurante.api.dto;

import com.projeto.restaurante.restaurante.domain.enums.MetodoPagamento;
import com.projeto.restaurante.restaurante.domain.enums.StatusPagamento;
import java.math.BigDecimal;

public record PagamentoDTO(
        Long id,
        Long pedidoId,
        BigDecimal valor,
        MetodoPagamento metodo,
        StatusPagamento status
) {}
