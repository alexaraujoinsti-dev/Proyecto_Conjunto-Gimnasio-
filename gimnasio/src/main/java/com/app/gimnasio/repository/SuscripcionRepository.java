package com.app.gimnasio.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.app.gimnasio.model.Socio;
import com.app.gimnasio.model.Suscripcion;

public interface SuscripcionRepository extends JpaRepository<Suscripcion, Integer> {
    @Query("""
           SELECT so.id AS idSocio,
                  so.nombre AS nombre,
                  so.apellidos AS apellidos,
                  so.dni AS dni,
                  pl.nombre AS nombrePlan,
                  pl.cuotaMensual AS cuotaMensual,
                  su.precioAplicado AS precioAplicado
           FROM Suscripcion su
           JOIN su.socio so
           JOIN su.plan pl
           WHERE su.fechaFin IS NULL
           ORDER BY so.apellidos ASC, so.nombre ASC
           """)
    List<Object[]> findSociosWithActiveSuscriptions();

    @Query ("SELECT so.nombre, so.dni FROM Suscripcion su JOIN su.socio so WHERE so.id = :id")
    List<Object[]> findSocio(@Param("id") Long id);

}
