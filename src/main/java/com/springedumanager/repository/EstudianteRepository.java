package com.springedumanager.repository;

import com.springedumanager.entity.Estudiante;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.List;

// Este repositorio concentra las consultas relacionadas con estudiantes.
public interface EstudianteRepository extends JpaRepository<Estudiante, Long> {
    boolean existsByCorreo(String correo);

    boolean existsByCorreoAndIdNot(String correo, Long id);

    boolean existsByRut(String rut);

    boolean existsByRutAndIdNot(String rut, Long id);

    Optional<Estudiante> findByRut(String rut);

    // Esta consulta trae a todos los estudiantes inscritos en un curso especifico.
    List<Estudiante> findAllByCursos_IdOrderByApellidoAscNombreAsc(Long cursoId);
}
