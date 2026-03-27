package com.springedumanager.service;

import com.springedumanager.entity.Estudiante;
import com.springedumanager.repository.EstudianteRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EstudianteServiceTest {

    @Mock
    private EstudianteRepository estudianteRepository;

    @InjectMocks
    private EstudianteService estudianteService;

    @Test
    void correoDuplicadoEnEstudianteNuevoDevuelveTrueSiYaExiste() {
        Estudiante estudiante = new Estudiante();
        estudiante.setCorreo("ana.lopez@example.com");

        when(estudianteRepository.existsByCorreo("ana.lopez@example.com")).thenReturn(true);

        assertTrue(estudianteService.correoDuplicado(estudiante));
    }

    @Test
    void rutDuplicadoEnEstudianteExistenteIgnoraSuPropioId() {
        Estudiante estudiante = new Estudiante();
        estudiante.setId(5L);
        estudiante.setRut("19543210-6");

        when(estudianteRepository.existsByRutAndIdNot("19543210-6", 5L)).thenReturn(false);

        assertFalse(estudianteService.rutDuplicado(estudiante));
    }
}
