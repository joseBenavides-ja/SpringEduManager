package com.springedumanager.service;

import com.springedumanager.dto.EvaluacionResumen;
import com.springedumanager.entity.Evaluacion;
import com.springedumanager.repository.EvaluacionRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Map;

@Service
public class EvaluacionService {

    // Este service maneja tanto el CRUD como el agrupamiento de evaluaciones.
    private final EvaluacionRepository evaluacionRepository;

    public EvaluacionService(EvaluacionRepository evaluacionRepository) {
        this.evaluacionRepository = evaluacionRepository;
    }

    public List<Evaluacion> listarTodas() {
        return evaluacionRepository.findAll();
    }

    public List<EvaluacionResumen> listarResumenes() {
        // Aqui agrupamos varias filas reales en un resumen mas facil de leer en pantalla.
        Map<String, List<Evaluacion>> evaluacionesAgrupadas = new LinkedHashMap<>();

        for (Evaluacion evaluacion : evaluacionRepository.findAllByOrderByIdAsc()) {
            // La combinacion titulo + curso se usa como llave para saber que resultados pertenecen a la misma evaluacion.
            String llave = evaluacion.getTitulo() + "||" + evaluacion.getCurso().getId();
            evaluacionesAgrupadas.computeIfAbsent(llave, key -> new ArrayList<>()).add(evaluacion);
        }

        List<EvaluacionResumen> resumenes = new ArrayList<>();

        for (List<Evaluacion> grupo : evaluacionesAgrupadas.values()) {
            // Tomamos la primera fila solo como referencia visual para abrir el detalle.
            Evaluacion referencia = grupo.getFirst();
            resumenes.add(new EvaluacionResumen(
                    referencia.getId(),
                    referencia.getTitulo(),
                    referencia.getCurso().getNombre(),
                    grupo.size()
            ));
        }

        return resumenes;
    }

    public long contar() {
        return evaluacionRepository.count();
    }

    public Evaluacion obtenerPorId(Long id) {
        return evaluacionRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Evaluacion no encontrada"));
    }

    public Evaluacion guardar(Evaluacion evaluacion) {
        return evaluacionRepository.save(evaluacion);
    }

    public void eliminarPorId(Long id) {
        evaluacionRepository.deleteById(id);
    }

    public List<Evaluacion> buscarPorEstudiante(Long estudianteId) {
        // Se usa para mostrar la ficha completa de un estudiante.
        return evaluacionRepository.findByEstudianteIdOrderByFechaDesc(estudianteId);
    }

    public List<Evaluacion> buscarResultadosDeLaMismaEvaluacion(Evaluacion evaluacion) {
        // Esta consulta recupera todos los alumnos que rindieron la misma actividad en el mismo curso.
        return evaluacionRepository.findByTituloAndCursoIdOrderByEstudianteApellidoAscEstudianteNombreAsc(
                evaluacion.getTitulo(),
                evaluacion.getCurso().getId()
        );
    }
}
