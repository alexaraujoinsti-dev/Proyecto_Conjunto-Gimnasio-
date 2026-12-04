package com.app.gimnasio.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.app.gimnasio.model.Plan;

public interface PlanRepository extends JpaRepository<Plan, Integer> {
    @Query ("""
            SELECT SUM(pl) FROM Plan pl GROUP BY pl.id
            """)
    List<Plan[]> getImporteTotalPorPlan();
}
