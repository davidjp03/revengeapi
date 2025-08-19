package com.glowup.revengeapi.dto;

import com.glowup.revengeapi.models.MediaType;
import jakarta.validation.constraints.*;

public record MediaDTO(
        Long id,

        @NotNull(message = "Debe seleccionar el tipo de media")
        MediaType type,

        @NotBlank(message = "La URL no puede estar vacía")
        String url,

        String caption,

        @NotNull(message = "Debe especificar el plan de venganza")
        Long revengePlanId
) {}
