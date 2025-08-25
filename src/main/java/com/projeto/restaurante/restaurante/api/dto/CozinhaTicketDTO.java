package com.projeto.restaurante.restaurante.api.dto;

import com.projeto.restaurante.restaurante.domain.enums.EtapaCozinha;
import java.time.OffsetDateTime;

public record CozinhaTicketDTO(
        Long id,
        Long pedidoId,
        EtapaCozinha etapa,
        OffsetDateTime criadoEm
) {}
