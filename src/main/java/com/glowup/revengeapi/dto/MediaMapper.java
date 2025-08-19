package com.glowup.revengeapi.dto;

import com.glowup.revengeapi.models.Media;
import com.glowup.revengeapi.models.RevengePlan;

public class MediaMapper {

    public static Media toEntity(MediaDTO dto, RevengePlan plan) {
        return Media.builder()
                .id(dto.id())
                .type(dto.type())
                .url(dto.url())
                .caption(dto.caption())
                .revengePlan(plan)
                .build();
    }

    public static MediaDTO toDTO(Media media) {
        return new MediaDTO(
                media.getId(),
                media.getType(),
                media.getUrl(),
                media.getCaption(),
                media.getRevengePlan() != null ? media.getRevengePlan().getId() : null
        );
    }
}