package com.glowup.revengeapi.dto;

import jakarta.validation.constraints.*;

public record CliqueDTO(
        Long id,

        @NotBlank(message = "El nombre del clique no puede estar vacío")
        String name,

        @NotBlank(message = "La descripción no puede estar vacía")
        String description
) {}
