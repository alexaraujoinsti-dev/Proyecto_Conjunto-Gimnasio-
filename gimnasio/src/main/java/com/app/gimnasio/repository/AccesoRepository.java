package com.app.gimnasio.repository;

import java.util.List;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.app.gimnasio.model.Acceso;
import com.app.gimnasio.model.Socio;


public interface AccesoRepository extends JpaRepository<Acceso, Integer> {
    @Query ("""
            SELECT a.id, a.fecha_entrada, a.fecha_salida, s.id, s.dni, s.nombre, s.apellidos, s.email, s.fecha_nacimiento, s.fecha_alta
            FROM Acceso a JOIN a.socio s ORDER BY a.id, s.id 
            """)
    List<Object[]> mostrarAccesosConSociosOrdenados();

    //contar cuántos Accesos tiene cada Socio o agrupar por el valor exacto del campo de texto
    //(por ejemplo, mismo día o turno en formato String).
    

    
}
    