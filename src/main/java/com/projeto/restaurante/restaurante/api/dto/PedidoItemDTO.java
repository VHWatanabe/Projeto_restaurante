package com.projeto.restaurante.restaurante.api.dto;

import java.math.BigDecimal;

public record PedidoItemDTO(
        Long id,
        Long produtoId,
        String produtoNome,
        Integer quantidade,
        BigDecimal precoUnitario,
        BigDecimal subtotal
) {}
