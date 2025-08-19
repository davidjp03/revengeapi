package com.glowup.revengeapi.controllers;

import com.glowup.revengeapi.models.Media;
import com.glowup.revengeapi.services.IMediaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/media")
public class MediaController {

    @Autowired
    private IMediaService mediaService;

    @GetMapping
    public List<Media> getAll() {
        return mediaService.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Media> getById(@PathVariable Long id) {
        Media media = mediaService.getById(id);
        if (media != null) {
            return ResponseEntity.ok(media);
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping
    public Media create(@RequestBody Media media) {
        return mediaService.create(media);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Media> update(@PathVariable Long id, @RequestBody Media media) {
        Media updated = mediaService.update(id, media);
        if (updated != null) {
            return ResponseEntity.ok(updated);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        try {
            mediaService.delete(id);
            return ResponseEntity.noContent().build();
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/type/{type}")
    public List<Media> getByType(@PathVariable String type) {
        return mediaService.getByType(type);
    }

}
