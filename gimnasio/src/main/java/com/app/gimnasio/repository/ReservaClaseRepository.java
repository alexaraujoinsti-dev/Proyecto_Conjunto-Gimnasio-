package com.app.gimnasio.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.app.gimnasio.model.ReservaClase;
import java.util.List;

public interface ReservaClaseRepository extends JpaRepository<ReservaClase, Integer> {
   //@Query("SELECT r, se, a FROM Reservas r JOIN r.socio s JOIN r.sesion se JOIN se.actividad a WHERE s.id = :id")
    //List<Object[]> findSesionAndActivityForSocio(@Param("id") int id);
}
