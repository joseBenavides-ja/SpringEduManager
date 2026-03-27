package com.springedumanager.repository;

import com.springedumanager.entity.Curso;
import org.springframework.data.jpa.repository.JpaRepository;

// El repositorio es la capa que habla directamente con la base de datos.
// Spring crea automaticamente la implementacion a partir de estos nombres.
public interface CursoRepository extends JpaRepository<Curso, Long> {
    boolean existsByNombre(String nombre);

    boolean existsByNombreAndIdNot(String nombre, Long id);
}
