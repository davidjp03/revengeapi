package com.glowup.revengeapi.dto;

import com.glowup.revengeapi.models.Bully;
import com.glowup.revengeapi.models.Clique;

public class BullyMapper {

    public static Bully toEntity(BullyDTO dto, Clique clique) {
        return Bully.builder()
                .id(dto.id())
                .name(dto.name())
                .nickname(dto.nickname())
                .role(dto.highSchoolRole())
                .bullyingReason(dto.bullyingReason())
                .levelOfAnnoyance(dto.levelOfAnnoyance())
                .clique(clique)
                .build();
    }

    public static BullyDTO toDTO(Bully bully) {
        return new BullyDTO(
                bully.getId(),
                bully.getName(),
                bully.getNickname(),
                bully.getRole(),
                bully.getBullyingReason(),
                bully.getLevelOfAnnoyance(),
                bully.getClique() != null ? bully.getClique().getId() : null
        );
    }
}
