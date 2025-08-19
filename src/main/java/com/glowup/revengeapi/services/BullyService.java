package com.glowup.revengeapi.services;

import com.glowup.revengeapi.dao.IBullyDao;
import com.glowup.revengeapi.models.Bully;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BullyService implements IBullyService {
    @Autowired
    private IBullyDao bullyDao;

    @Override
    public List<Bully> getAll() {
        return bullyDao.findAll();
    }

    @Override
    public Bully getById(Long id) {
        return bullyDao.findById(id).orElse(null);
    }

    @Override
    public Bully create(Bully bully) {
        return bullyDao.save(bully);
    }

    @Override
    public Bully update(Long id, Bully bully) {
        if (bullyDao.existsById(id)) {
            bully.setId(id);
            return bullyDao.save(bully);
        }
        return null; // or throw an exception if preferred
    }

    @Override
    public void delete(Long id) {
        if (bullyDao.existsById(id)) {
            bullyDao.deleteById(id);
        } else {
            throw new IllegalArgumentException("Bully with id " + id + " does not exist.");
        }
    }

    @Override
    public List<Bully> getByClique(Long cliqueId) {
        return bullyDao.findByCliqueId(cliqueId);
    }


}
