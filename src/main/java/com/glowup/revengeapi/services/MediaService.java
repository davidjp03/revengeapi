package com.glowup.revengeapi.services;
import org.springframework.stereotype.Service;

import com.glowup.revengeapi.dao.IMediaDao;
import com.glowup.revengeapi.models.Media;
import java.util.List;

@Service
public class MediaService implements IMediaService {

    private final IMediaDao mediaDao;

    public MediaService(IMediaDao mediaDao) {
        this.mediaDao = mediaDao;
    }

    @Override
    public List<Media> getAll() {
        return mediaDao.findAll();
    }

    @Override
    public Media getById(Long id) {
        return mediaDao.findById(id).orElse(null);
    }

    @Override
    public List<Media> getByRevengePlanId(Long planId) {
        return mediaDao.findByRevengePlanId(planId);
    }

    @Override
    public Media create(Media media) {
        return mediaDao.save(media);
    }

    @Override
    public Media update(Long id, Media media) {
        if (mediaDao.existsById(id)) {
            media.setId(id);
            return mediaDao.save(media);
        }
        return null;
    }

    @Override
    public void delete(Long id) {
        mediaDao.deleteById(id);
    }

    @Override
    public List<Media> getByType(String type) {
        return mediaDao.findByType(type);
    }
    
}
