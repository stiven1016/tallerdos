package com.lpados.tallerdos.controller;

import com.lpados.tallerdos.entity.Curso;
import com.lpados.tallerdos.entity.Estudiante;
import com.lpados.tallerdos.repository.CursoRepository;
import com.lpados.tallerdos.repository.EstudianteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class ApiController {
    
    @Autowired
    private CursoRepository cursoRepository;
    
    @Autowired
    private EstudianteRepository estudianteRepository;
    
    @GetMapping("/cursos")
    public ResponseEntity<List<Curso>> listarCursos() {
        List<Curso> cursos = cursoRepository.findAll();
        return ResponseEntity.ok(cursos);
    }
    
    @GetMapping("/estudiantes/{cursoId}")
    public ResponseEntity<List<Estudiante>> obtenerEstudiantesPorCurso(@PathVariable Long cursoId) {
        List<Estudiante> estudiantes = estudianteRepository.findByCursoId(cursoId);
        return ResponseEntity.ok(estudiantes);
    }
}