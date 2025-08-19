package com.glowup.revengeapi.dao;

import com.glowup.revengeapi.models.Clique;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ICliqueDao extends JpaRepository<Clique, Long> {

    Clique findByName(String name);

}
