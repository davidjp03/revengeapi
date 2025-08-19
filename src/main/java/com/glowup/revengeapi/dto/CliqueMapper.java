package com.glowup.revengeapi.dto;

import com.glowup.revengeapi.models.Clique;

public class CliqueMapper {

    public static Clique toEntity(CliqueDTO dto) {
        return Clique.builder()
                .id(dto.id())
                .name(dto.name())
                .description(dto.description())
                .build();
    }

    public static CliqueDTO toDTO(Clique clique) {
        return new CliqueDTO(
                clique.getId(),
                clique.getName(),
                clique.getDescription()
        );
    }
}