package com.app.gimnasio.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.app.gimnasio.model.Socio;

public interface SocioRepository extends JpaRepository<Socio, Integer> {
    @Query ("SELECT s FROM Socio s WHERE dni = :dni")
    Socio findByDni(@Param("dni") String dni);
    

}
