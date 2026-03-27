package com.springedumanager.service;

import com.springedumanager.entity.Estudiante;
import com.springedumanager.repository.EstudianteRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

@Service
public class EstudianteService {

    // Este service concentra la logica relacionada con estudiantes.
    private final EstudianteRepository estudianteRepository;

    public EstudianteService(EstudianteRepository estudianteRepository) {
        this.estudianteRepository = estudianteRepository;
    }

    public List<Estudiante> listarTodos() {
        return estudianteRepository.findAll();
    }

    public long contar() {
        return estudianteRepository.count();
    }

    public Estudiante obtenerPorId(Long id) {
        // Si el id no existe, avisamos con una excepcion simple.
        return estudianteRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Estudiante no encontrado"));
    }

    public Estudiante guardar(Estudiante estudiante) {
        return estudianteRepository.save(estudiante);
    }

    public void eliminarPorId(Long id) {
        estudianteRepository.deleteById(id);
    }

    public boolean correoDuplicado(Estudiante estudiante) {
        // Si es nuevo, basta revisar si el correo ya existe.
        if (estudiante.getId() == null) {
            return estudianteRepository.existsByCorreo(estudiante.getCorreo());
        }

        // Si se esta editando, ignoramos el mismo registro actual.
        return estudianteRepository.existsByCorreoAndIdNot(estudiante.getCorreo(), estudiante.getId());
    }

    public boolean rutDuplicado(Estudiante estudiante) {
        // La misma idea del correo, pero aplicada al rut.
        if (estudiante.getId() == null) {
            return estudianteRepository.existsByRut(estudiante.getRut());
        }

        return estudianteRepository.existsByRutAndIdNot(estudiante.getRut(), estudiante.getId());
    }

    public Optional<Estudiante> buscarPorRut(String rut) {
        // Se usa en la busqueda rapida de la pagina principal.
        return estudianteRepository.findByRut(rut);
    }

    public List<Estudiante> buscarPorCurso(Long cursoId) {
        // Devuelve a los alumnos que pertenecen a un curso especifico.
        return estudianteRepository.findAllByCursos_IdOrderByApellidoAscNombreAsc(cursoId);
    }
}
