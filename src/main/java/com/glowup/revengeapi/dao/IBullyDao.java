package com.glowup.revengeapi.dao;

import com.glowup.revengeapi.models.Bully;
import com.glowup.revengeapi.models.HighSchoolRole;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface IBullyDao extends JpaRepository<Bully, Long> {
    List<Bully> findByCliqueId(Long cliqueId); // Para ver todos los bullies de un grupo
    List<Bully> findByRole(HighSchoolRole role); // ✅ Corregido
    List<Bully> findByLevelOfAnnoyance(int level); // Puedes descomentar si lo necesitas
}
