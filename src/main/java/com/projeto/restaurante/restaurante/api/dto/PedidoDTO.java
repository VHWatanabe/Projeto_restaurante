package com.projeto.restaurante.restaurante.api.dto;

import com.projeto.restaurante.restaurante.domain.enums.StatusPedido;
import java.math.BigDecimal;
import java.util.List;

public record PedidoDTO(
        Long id,
        Long mesaId,
        StatusPedido status,
        BigDecimal total,
        List<PedidoItemDTO> itens
) {}
