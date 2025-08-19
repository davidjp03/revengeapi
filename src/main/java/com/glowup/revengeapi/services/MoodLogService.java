package com.glowup.revengeapi.services;

import com.glowup.revengeapi.dao.IMoodLogDao;
import com.glowup.revengeapi.models.MoodLog;
import java.time.LocalDate;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class MoodLogService implements IMoodLogService {

    private final IMoodLogDao moodLogDAO;

    public MoodLogService(IMoodLogDao moodLogDAO) {
        this.moodLogDAO = moodLogDAO;
    }

    @Override
    public List<MoodLog> getAll() {
        return moodLogDAO.findAll();
    }

    @Override
    public MoodLog getById(Long id) {
        return moodLogDAO.findById(id).orElse(null);
    }

    @Override
    public List<MoodLog> getByDateRange(LocalDate start, LocalDate end) {
        return moodLogDAO.findByDateBetween(start, end);
    }

    @Override
    public List<MoodLog> getByMoodLevelAbove(int level) {
        return moodLogDAO.findByMoodLevelGreaterThan(level);
    }

    @Override
    public List<MoodLog> getByMoodLevelBelow(int level) {
        return moodLogDAO.findByMoodLevelLessThan(level);
    }

    @Override
    public MoodLog create(MoodLog moodLog) {
        return moodLogDAO.save(moodLog);
    }

    @Override
    public MoodLog update(Long id, MoodLog moodLog) {
        if (moodLogDAO.existsById(id)) {
            moodLog.setId(id);
            return moodLogDAO.save(moodLog);
        }
        return null;
    }

    @Override
    public void delete(Long id) {
        moodLogDAO.deleteById(id);
    }

}
