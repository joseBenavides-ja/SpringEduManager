package com.springedumanager.service;

import com.springedumanager.dto.EvaluacionResumen;
import com.springedumanager.entity.Curso;
import com.springedumanager.entity.Estudiante;
import com.springedumanager.entity.Evaluacion;
import com.springedumanager.repository.EvaluacionRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EvaluacionServiceTest {

    @Mock
    private EvaluacionRepository evaluacionRepository;

    @InjectMocks
    private EvaluacionService evaluacionService;

    @Test
    void listarResumenesAgrupaEvaluacionesPorTituloYCurso() {
        Curso java = new Curso(1001L, "Java Basico", "Curso");
        Curso spring = new Curso(1002L, "Spring Boot", "Curso");

        Estudiante ana = new Estudiante();
        ana.setNombre("Ana");
        ana.setApellido("Lopez");

        Estudiante bruno = new Estudiante();
        bruno.setNombre("Bruno");
        bruno.setApellido("Martinez");

        Evaluacion evaluacion1 = new Evaluacion(1L, "Prueba Java 1", LocalDate.of(2026, 3, 10), 6.2, ana, java);
        Evaluacion evaluacion2 = new Evaluacion(2L, "Prueba Java 1", LocalDate.of(2026, 3, 11), 5.9, bruno, java);
        Evaluacion evaluacion3 = new Evaluacion(3L, "Proyecto Spring", LocalDate.of(2026, 3, 18), 6.8, ana, spring);

        when(evaluacionRepository.findAllByOrderByIdAsc()).thenReturn(List.of(evaluacion1, evaluacion2, evaluacion3));

        List<EvaluacionResumen> resumenes = evaluacionService.listarResumenes();

        assertEquals(2, resumenes.size());
        assertEquals("Prueba Java 1", resumenes.getFirst().getTitulo());
        assertEquals(2, resumenes.getFirst().getCantidadAlumnos());
        assertEquals("Proyecto Spring", resumenes.get(1).getTitulo());
        assertEquals(1, resumenes.get(1).getCantidadAlumnos());
    }
}
