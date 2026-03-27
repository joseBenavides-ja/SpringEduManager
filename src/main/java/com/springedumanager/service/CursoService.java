package com.springedumanager.service;

import com.springedumanager.entity.Curso;
import com.springedumanager.repository.CursoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class CursoService {

    // El service es la capa intermedia entre el controlador y el repositorio.
    private final CursoRepository cursoRepository;

    public CursoService(CursoRepository cursoRepository) {
        this.cursoRepository = cursoRepository;
    }

    public List<Curso> listarTodos() {
        // Devuelve todos los cursos guardados.
        return cursoRepository.findAll();
    }

    public long contar() {
        return cursoRepository.count();
    }

    public Curso obtenerPorId(Long id) {
        // Si no encuentra el curso, lanzamos un error controlado.
        return cursoRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Curso no encontrado"));
    }

    public List<Curso> obtenerPorIds(List<Long> ids) {
        // Esto sirve cuando en un formulario se seleccionan varios cursos por id.
        if (ids == null || ids.isEmpty()) {
            return List.of();
        }

        return cursoRepository.findAllById(ids);
    }

    public Curso guardar(Curso curso) {
        // Spring decide si guarda uno nuevo o actualiza uno existente segun el id.
        return cursoRepository.save(curso);
    }

    public void eliminarPorId(Long id) {
        cursoRepository.deleteById(id);
    }

    public boolean idDuplicado(Long id) {
        // Lo usamos para evitar que se repita el id de un curso nuevo.
        return cursoRepository.existsById(id);
    }

    public boolean nombreDuplicado(Curso curso) {
        // Si es nuevo, basta revisar si el nombre ya existe.
        if (curso.getId() == null) {
            return cursoRepository.existsByNombre(curso.getNombre());
        }

        // Si se esta editando, ignoramos el mismo registro actual.
        return cursoRepository.existsByNombreAndIdNot(curso.getNombre(), curso.getId());
    }
}
