package com.glowup.revengeapi.dto;

import com.glowup.revengeapi.models.MoodLog;

public class MoodLogMapper {

    public static MoodLog toEntity(MoodLogDTO dto) {
        return MoodLog.builder()
                .id(dto.id())
                .date(dto.date())
                .moodLevel(dto.moodLevel())
                .note(dto.note())
                .build();
    }

    public static MoodLogDTO toDTO(MoodLog log) {
        return new MoodLogDTO(
                log.getId(),
                log.getDate(),
                log.getMoodLevel(),
                log.getNote()
        );
    }
}