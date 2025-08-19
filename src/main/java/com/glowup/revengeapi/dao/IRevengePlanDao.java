package com.glowup.revengeapi.dao;
import com.glowup.revengeapi.models.RevengePlan;
import com.glowup.revengeapi.models.SuccessLevel;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface IRevengePlanDao extends JpaRepository<RevengePlan, Long> {

    List<RevengePlan> findByBullyId(Long bullyId); // Para ver todos los planes de venganza de un bully específico

    List<RevengePlan> findByIsExecutedTrue(); // Para ver todos los planes de venganza que ya se ejecutaron

    List<RevengePlan> findBySuccessLevel(SuccessLevel level); // Filtrar por nivel de éxito del plan de venganza

    


}
