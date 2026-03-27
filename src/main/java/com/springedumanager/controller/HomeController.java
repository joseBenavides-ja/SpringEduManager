package com.springedumanager.controller;

import com.springedumanager.service.CursoService;
import com.springedumanager.service.EstudianteService;
import com.springedumanager.service.EvaluacionService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.springedumanager.entity.Curso;
import com.springedumanager.entity.Estudiante;
import com.springedumanager.entity.Evaluacion;

import java.util.List;
import java.util.NoSuchElementException;

@Controller
public class HomeController {

    // Este controlador maneja la portada, el login y la busqueda general del sistema.
    private final EstudianteService estudianteService;
    private final CursoService cursoService;
    private final EvaluacionService evaluacionService;

    public HomeController(EstudianteService estudianteService,
                          CursoService cursoService,
                          EvaluacionService evaluacionService) {
        this.estudianteService = estudianteService;
        this.cursoService = cursoService;
        this.evaluacionService = evaluacionService;
    }

    @GetMapping("/")
    public String inicio(Model model) {
        // Estos contadores se muestran en la pagina principal.
        model.addAttribute("totalEstudiantes", estudianteService.contar());
        model.addAttribute("totalCursos", cursoService.contar());
        model.addAttribute("totalEvaluaciones", evaluacionService.contar());
        return "index";
    }

    @GetMapping("/login")
    public String login(@RequestParam(name = "error", required = false) String error,
                        @RequestParam(name = "logout", required = false) String logout,
                        Model model) {
        // Si el login falla o la sesion se cierra, mostramos un mensaje simple en pantalla.
        if (error != null) {
            model.addAttribute("mensajeError", "Credenciales incorrectas. Intenta nuevamente.");
        }
        if (logout != null) {
            model.addAttribute("mensajeExito", "Sesion cerrada correctamente.");
        }
        return "login";
    }

    @PostMapping("/buscar")
    public String buscarRegistro(@RequestParam("tipoBusqueda") String tipoBusqueda,
                                 @RequestParam("valorBusqueda") String valorBusqueda,
                                 RedirectAttributes redirectAttributes,
                                 Model model) {
        // Limpiamos espacios para evitar errores cuando el usuario escribe accidentalmente un espacio.
        String valorLimpio = valorBusqueda == null ? "" : valorBusqueda.trim();

        if (valorLimpio.isEmpty()) {
            redirectAttributes.addFlashAttribute("mensajeError", "Debes escribir un valor para buscar.");
            return "redirect:/";
        }

        try {
            // Si la busqueda es por rut, buscamos directamente al estudiante.
            if ("rut".equals(tipoBusqueda)) {
                return estudianteService.buscarPorRut(valorLimpio)
                        .map(estudiante -> mostrarResultadoEstudiante(model, estudiante))
                        .orElseGet(() -> {
                            redirectAttributes.addFlashAttribute("mensajeError", "No se encontro un estudiante con ese rut.");
                            return "redirect:/";
                        });
            }

            // Para curso y evaluacion esperamos un numero, por eso primero lo convertimos.
            Long idBuscado = Long.parseLong(valorLimpio);

            if ("curso".equals(tipoBusqueda)) {
                Curso curso = cursoService.obtenerPorId(idBuscado);
                return mostrarResultadoCurso(model, curso);
            }

            if ("evaluacion".equals(tipoBusqueda)) {
                Evaluacion evaluacion = evaluacionService.obtenerPorId(idBuscado);
                return mostrarResultadoEvaluacion(model, evaluacion);
            }
        } catch (NumberFormatException ex) {
            redirectAttributes.addFlashAttribute("mensajeError", "Para curso y evaluacion debes escribir un numero.");
            return "redirect:/";
        } catch (NoSuchElementException ex) {
            redirectAttributes.addFlashAttribute("mensajeError", "No se encontro un registro con ese valor.");
            return "redirect:/";
        }

        redirectAttributes.addFlashAttribute("mensajeError", "Tipo de busqueda no valido.");
        return "redirect:/";
    }

    private String mostrarResultadoEstudiante(Model model, Estudiante estudiante) {
        // Guardamos en el modelo todo lo necesario para armar la vista de resultados del estudiante.
        model.addAttribute("tipoResultado", "estudiante");
        model.addAttribute("estudianteEncontrado", estudiante);
        model.addAttribute("evaluacionesDelEstudiante", evaluacionService.buscarPorEstudiante(estudiante.getId()));
        return "busqueda-resultados";
    }

    private String mostrarResultadoCurso(Model model, Curso curso) {
        // En el caso del curso, tambien llevamos la lista de alumnos que estan inscritos.
        model.addAttribute("tipoResultado", "curso");
        model.addAttribute("cursoEncontrado", curso);
        model.addAttribute("estudiantesDelCurso", estudianteService.buscarPorCurso(curso.getId()));
        return "busqueda-resultados";
    }

    private String mostrarResultadoEvaluacion(Model model, Evaluacion evaluacion) {
        // Aqui usamos una evaluacion como referencia para mostrar a todos los alumnos que rindieron esa misma actividad.
        List<Evaluacion> resultados = evaluacionService.buscarResultadosDeLaMismaEvaluacion(evaluacion);
        model.addAttribute("tipoResultado", "evaluacion");
        model.addAttribute("evaluacionEncontrada", evaluacion);
        model.addAttribute("resultadosEvaluacion", resultados);
        return "busqueda-resultados";
    }
}
