package com.lpados.tallerdos.config;

import com.lpados.tallerdos.entity.Curso;
import com.lpados.tallerdos.entity.Estudiante;
import com.lpados.tallerdos.repository.CursoRepository;
import com.lpados.tallerdos.repository.EstudianteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {
    
    @Autowired
    private CursoRepository cursoRepository;
    
    @Autowired
    private EstudianteRepository estudianteRepository;
    @Override
    public void run(String... args) throws Exception {
       
        if (cursoRepository.count() == 0) {
            inicializarDatos();
        }
    }
    
    private void inicializarDatos() {
        Curso sistemasOperativos = new Curso("Fundamentos de sistemas operativos", "Sistemas Operativos");
        Curso baseDatos = new Curso("Diseño y administración de bases de datos", "Base de Datos");
        Curso programacion = new Curso("Programación orientada a objetos", "Programación");
        
        cursoRepository.save(sistemasOperativos);
        cursoRepository.save(baseDatos);
        cursoRepository.save(programacion);
        
        estudianteRepository.save(new Estudiante("ojimenez@gmail.com", "Olga Lucía Jiménez", sistemasOperativos));
        estudianteRepository.save(new Estudiante("pedrohurtado@uniremington.edu.co", "Pedro Luis Hurtado López", sistemasOperativos));
        estudianteRepository.save(new Estudiante("amcatalina@eafit.edu.co", "Catalina Álvarez Mesa", sistemasOperativos));
        
        estudianteRepository.save(new Estudiante("maria.garcia@email.com", "María García Pérez", baseDatos));
        estudianteRepository.save(new Estudiante("carlos.rodriguez@email.com", "Carlos Rodríguez Silva", baseDatos));
        estudianteRepository.save(new Estudiante("ana.martinez@email.com", "Ana Martínez López", baseDatos));
        estudianteRepository.save(new Estudiante("luis.fernandez@email.com", "Luis Fernández García", baseDatos));
        
        estudianteRepository.save(new Estudiante("sofia.hernandez@email.com", "Sofía Hernández Ruiz", programacion));
        estudianteRepository.save(new Estudiante("diego.morales@email.com", "Diego Morales Castro", programacion));
        estudianteRepository.save(new Estudiante("carmen.torres@email.com", "Carmen Torres Jiménez", programacion));
        estudianteRepository.save(new Estudiante("rafael.vargas@email.com", "Rafael Vargas Mendoza", programacion));
        estudianteRepository.save(new Estudiante("patricia.cruz@email.com", "Patricia Cruz Delgado", programacion));
        
        System.out.println("Datos iniciales cargados correctamente:");
        System.out.println("- " + cursoRepository.count() + " cursos");
        System.out.println("- " + estudianteRepository.count() + " estudiantes");
    }
}