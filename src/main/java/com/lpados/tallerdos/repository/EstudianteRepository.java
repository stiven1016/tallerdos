package com.lpados.tallerdos.repository;

import com.lpados.tallerdos.entity.Estudiante;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface EstudianteRepository extends JpaRepository<Estudiante, Long> {
    
    @Query("SELECT e FROM Estudiante e WHERE e.curso.id = :cursoId")
    List<Estudiante> findByCursoId(@Param("cursoId") Long cursoId);
}