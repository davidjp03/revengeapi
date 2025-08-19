package com.glowup.revengeapi.services;

import com.glowup.revengeapi.models.RevengePlan;

import java.util.List;

public interface IRevengePlanService {
    List<RevengePlan> getAll();
    RevengePlan getById(Long id);
    RevengePlan create(RevengePlan revengePlan);
    RevengePlan update(Long id, RevengePlan revengePlan);
    void delete(Long id);
    List<RevengePlan> getByBully(Long bullyId);
}
