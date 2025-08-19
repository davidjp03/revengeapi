package com.glowup.revengeapi.services;
import com.glowup.revengeapi.models.Bully;
import java.util.List;

public interface IBullyService {
     List<Bully> getAll();
     Bully getById(Long id);
     Bully create(Bully bully);
     Bully update(Long id, Bully bully);
     void delete(Long id);
     List<Bully> getByClique(Long cliqueId);
}
