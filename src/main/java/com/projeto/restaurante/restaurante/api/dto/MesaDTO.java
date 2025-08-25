package com.projeto.restaurante.restaurante.api.dto;

import com.projeto.restaurante.restaurante.domain.enums.StatusMesa;

public record MesaDTO(
        Long id,
        Integer numero,
        StatusMesa status
) {}
