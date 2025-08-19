package com.glowup.revengeapi.dto;

import com.glowup.revengeapi.models.HighSchoolRole;
import jakarta.validation.constraints.*;

public record BullyDTO(
        Long id,

        @NotBlank(message = "El nombre no puede estar vacío")
        String name,

        @NotBlank(message = "El apodo no puede estar vacío")
        String nickname,

        @NotNull(message = "Debes seleccionar un rol")
        HighSchoolRole highSchoolRole,

        @NotBlank(message = "Debe indicar la razón del bullying")
        String bullyingReason,

        @Min(value = 1, message = "Mínimo 1")
        @Max(value = 10, message = "Máximo 10")
        int levelOfAnnoyance,

        @NotNull(message = "Debe indicar el clique")
        Long cliqueId
) {}
