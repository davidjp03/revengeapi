package com.glowup.revengeapi.controllers;

import com.glowup.revengeapi.models.MoodLog;
import com.glowup.revengeapi.services.IMoodLogService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/moodlogs")
public class MoodLogController {

    private final IMoodLogService moodLogService;

    public MoodLogController(IMoodLogService moodLogService) {
        this.moodLogService = moodLogService;
    }

    @GetMapping
    public List<MoodLog> getAll() {
        return moodLogService.getAll();
    }

    @GetMapping("/{id}")
    public MoodLog getById(@PathVariable Long id) {
        return moodLogService.getById(id);
    }

    @PostMapping
    public MoodLog create(@RequestBody MoodLog moodLog) {
        return moodLogService.create(moodLog);
    }

    @PutMapping("/{id}")
    public MoodLog update(@PathVariable Long id, @RequestBody MoodLog moodLog) {
        return moodLogService.update(id, moodLog);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        moodLogService.delete(id);
    }
}
