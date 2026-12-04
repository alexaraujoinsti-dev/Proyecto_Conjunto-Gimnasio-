package com.app.gimnasio.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.app.gimnasio.model.Sesion;

import jakarta.persistence.QueryHint;


public interface SesionRepository extends JpaRepository<Sesion, Integer>{
    @Query ("""
            SELECT ac.nombre AS nombreActividad, 
            mon.nombre AS nombreMonitor, 
            sa.nombre AS nombreSala FROM Sesion se 
            JOIN se.actividad ac
            JOIN se.monitor mon
            JOIN se.sala sa
            """)
    List<Object[]> findSesionActividadMonitorSala();

   
}
