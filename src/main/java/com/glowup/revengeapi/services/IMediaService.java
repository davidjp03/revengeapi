package com.glowup.revengeapi.services;

import com.glowup.revengeapi.models.Media;

import java.util.List;

public interface IMediaService {
    List<Media> getAll();
    Media getById(Long id);
    List<Media> getByRevengePlanId(Long planId);
    List<Media> getByType(String type); 
    Media create(Media media);
    Media update(Long id, Media media);
    void delete(Long id);
}
