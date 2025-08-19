package com.glowup.revengeapi.dto;

import com.glowup.revengeapi.models.SuccessLevel;
import jakarta.validation.constraints.*;

import java.time.LocalDate;

public record RevengePlanDTO(
        Long id,

        @NotBlank(message = "El título es obligatorio")
        String title,

        @NotBlank(message = "La descripción no puede estar vacía")
        String description,

        Boolean isExecuted,

        @NotNull(message = "La fecha de planeación es obligatoria")
        LocalDate datePlanned,

        SuccessLevel successLevel,

        @NotNull(message = "Debe especificar el bully asociado")
        Long bullyId
) {}
