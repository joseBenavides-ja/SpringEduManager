package com.springedumanager.repository;

import com.springedumanager.entity.Evaluacion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

// Este repositorio contiene las consultas para leer evaluaciones desde la base.
public interface EvaluacionRepository extends JpaRepository<Evaluacion, Long> {
    // Se usa para agrupar evaluaciones respetando el orden original de los ids.
    List<Evaluacion> findAllByOrderByIdAsc();

    // Trae todas las evaluaciones hechas por un estudiante.
    List<Evaluacion> findByEstudianteIdOrderByFechaDesc(Long estudianteId);

    // Trae todos los resultados que pertenecen a la misma evaluacion agrupada.
    List<Evaluacion> findByTituloAndCursoIdOrderByEstudianteApellidoAscEstudianteNombreAsc(String titulo, Long cursoId);
}
