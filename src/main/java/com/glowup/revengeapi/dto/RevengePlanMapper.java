package com.glowup.revengeapi.dto;

import com.glowup.revengeapi.models.RevengePlan;
import com.glowup.revengeapi.models.Bully;

public class RevengePlanMapper {

    public static RevengePlan toEntity(RevengePlanDTO dto, Bully bully) {
        return RevengePlan.builder()
                .id(dto.id())
                .title(dto.title())
                .description(dto.description())
                .isExecuted(dto.isExecuted())
                .datePlanned(dto.datePlanned())
                .successLevel(dto.successLevel())
                .bully(bully)
                .build();
    }

    public static RevengePlanDTO toDTO(RevengePlan plan) {
        return new RevengePlanDTO(
                plan.getId(),
                plan.getTitle(),
                plan.getDescription(),
                plan.getIsExecuted(),
                plan.getDatePlanned(),
                plan.getSuccessLevel(),
                plan.getBully() != null ? plan.getBully().getId() : null
        );
    }
}