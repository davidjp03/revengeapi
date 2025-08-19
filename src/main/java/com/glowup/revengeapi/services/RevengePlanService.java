package com.glowup.revengeapi.services;

import com.glowup.revengeapi.dao.IRevengePlanDao;
import com.glowup.revengeapi.models.RevengePlan;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RevengePlanService implements IRevengePlanService {

    @Autowired
    private IRevengePlanDao revengePlanDao;

    @Override
    public List<RevengePlan> getAll() {
        return revengePlanDao.findAll();
    }

    @Override
    public RevengePlan getById(Long id) {
        return revengePlanDao.findById(id).orElse(null);
    }

    @Override
    public RevengePlan create(RevengePlan revengePlan) {
        return revengePlanDao.save(revengePlan);
    }

    @Override
    public RevengePlan update(Long id, RevengePlan revengePlan) {
        if (revengePlanDao.existsById(id)) {
            revengePlan.setId(id);
            return revengePlanDao.save(revengePlan);
        }
        return null; // O lanzar excepción si prefieres
    }

    @Override
    public void delete(Long id) {
        if (revengePlanDao.existsById(id)) {
            revengePlanDao.deleteById(id);
        } else {
            throw new IllegalArgumentException("RevengePlan con id " + id + " no existe.");
        }
    }

    @Override
    public List<RevengePlan> getByBully(Long bullyId) {
        return revengePlanDao.findByBullyId(bullyId);
    }
}
