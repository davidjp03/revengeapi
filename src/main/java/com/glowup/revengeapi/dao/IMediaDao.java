package com.glowup.revengeapi.dao;

import com.glowup.revengeapi.models.Media;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface IMediaDao extends JpaRepository<Media, Long> {

    List<Media> findByType(String type); // Filtrar medios por tipo

    List<Media> findByRevengePlanBullyId(Long bullyId); // ✅ Corregido: medios por bully

    List<Media> findByRevengePlanId(Long revengePlanId); // Medios por plan
}
