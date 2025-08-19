package com.glowup.revengeapi.dao;

import com.glowup.revengeapi.models.MoodLog;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface IMoodLogDao extends JpaRepository<MoodLog, Long> {

    List<MoodLog> findByDateBetween(LocalDate start, LocalDate end);
    List<MoodLog> findByMoodLevelGreaterThan(int level);
    List<MoodLog> findByMoodLevelLessThan(int level);
}
