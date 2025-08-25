package com.projeto.restaurante.restaurante.api.dto;

import jakarta.validation.constraints.*;

public record MesaCreateDTO(
        @NotNull @Positive Integer numero
) {}
