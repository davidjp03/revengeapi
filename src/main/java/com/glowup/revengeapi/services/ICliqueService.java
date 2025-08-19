package com.glowup.revengeapi.services;

import com.glowup.revengeapi.models.Clique;

import java.util.List;

public interface ICliqueService {
    List<Clique> getAll();
    Clique getById(Long id);
    Clique getByName(String name);
    Clique create(Clique clique);
    Clique update(Long id, Clique clique);
    void delete(Long id);
}
