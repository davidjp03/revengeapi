package com.glowup.revengeapi.services;

import com.glowup.revengeapi.dao.ICliqueDao;
import com.glowup.revengeapi.models.Clique;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class CliqueService implements ICliqueService {

    private final ICliqueDao cliqueDao;

    public CliqueService(ICliqueDao cliqueDao) {
        this.cliqueDao = cliqueDao;
    }

    @Override
    public List<Clique> getAll() {
        return cliqueDao.findAll();
    }

    @Override
    public Clique getById(Long id) {
        return cliqueDao.findById(id).orElse(null);
    }

    @Override
    public Clique getByName(String name) {
        return cliqueDao.findByName(name);
    }

    @Override
    public Clique create(Clique clique) {
        return cliqueDao.save(clique);
    }

    @Override
    public Clique update(Long id, Clique clique) {
        if (cliqueDao.existsById(id)) {
            clique.setId(id);
            return cliqueDao.save(clique);
        }
        return null;
    }

    @Override
    public void delete(Long id) {
        if (cliqueDao.existsById(id)) {
            cliqueDao.deleteById(id);
        }
    }
    
}
