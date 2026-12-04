package com.app.gimnasio.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.app.gimnasio.model.Actividad;

public interface ActividadRepository extends JpaRepository<Actividad, Long> {




}
