package com.glowup.revengeapi.dto;

import jakarta.validation.constraints.*;

import java.time.LocalDate;

public record MoodLogDTO(
        Long id,

        @NotNull(message = "La fecha no puede estar vacía")
        LocalDate date,

        @Min(value = 1, message = "El estado de ánimo debe ser mínimo 1")
        @Max(value = 10, message = "El estado de ánimo debe ser máximo 10")
        int moodLevel,

        String note
) {}
