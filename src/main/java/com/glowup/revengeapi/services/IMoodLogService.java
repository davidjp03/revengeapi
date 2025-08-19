package com.glowup.revengeapi.services;

import com.glowup.revengeapi.models.MoodLog;

import java.time.LocalDate;
import java.util.List;

public interface IMoodLogService {
    List<MoodLog> getAll();
    MoodLog getById(Long id);
    List<MoodLog> getByDateRange(LocalDate start, LocalDate end);
    List<MoodLog> getByMoodLevelAbove(int level);
    List<MoodLog> getByMoodLevelBelow(int level);
    MoodLog create(MoodLog moodLog);
    MoodLog update(Long id, MoodLog moodLog);
    void delete(Long id);
}
