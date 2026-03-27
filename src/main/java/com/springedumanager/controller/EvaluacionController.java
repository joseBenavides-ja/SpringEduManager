package com.springedumanager.controller;

import com.springedumanager.entity.Curso;
import com.springedumanager.entity.Estudiante;
import com.springedumanager.entity.Evaluacion;
import com.springedumanager.service.CursoService;
import com.springedumanager.service.EstudianteService;
import com.springedumanager.service.EvaluacionService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;
import java.util.NoSuchElementException;

@Controller
@RequestMapping("/evaluaciones")
public class EvaluacionController {

    // Este controlador maneja el modulo de evaluaciones.
    private final EvaluacionService evaluacionService;
    private final EstudianteService estudianteService;
    private final CursoService cursoService;

    public EvaluacionController(EvaluacionService evaluacionService,
                                EstudianteService estudianteService,
                                CursoService cursoService) {
        this.evaluacionService = evaluacionService;
        this.estudianteService = estudianteService;
        this.cursoService = cursoService;
    }

    @GetMapping
    public String listarEvaluaciones(Model model) {
        // En vez de mostrar una fila por alumno, mostramos un resumen por evaluacion.
        model.addAttribute("evaluaciones", evaluacionService.listarResumenes());
        return "evaluaciones-lista";
    }

    @GetMapping("/detalle/{id}")
    public String verDetalleEvaluacion(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        try {
            // Tomamos una evaluacion como referencia para mostrar el detalle completo del grupo.
            Evaluacion evaluacion = evaluacionService.obtenerPorId(id);
            model.addAttribute("evaluacion", evaluacion);
            model.addAttribute("resultados", evaluacionService.buscarResultadosDeLaMismaEvaluacion(evaluacion));
            return "evaluaciones-detalle";
        } catch (NoSuchElementException ex) {
            redirectAttributes.addFlashAttribute("mensajeError", "La evaluacion no existe");
            return "redirect:/evaluaciones";
        }
    }

    @GetMapping("/nuevo")
    public String mostrarFormulario(Model model) {
        Evaluacion evaluacion = new Evaluacion();
        evaluacion.setFecha(LocalDate.now());
        return cargarFormulario(model, evaluacion, false);
    }

    @PostMapping("/guardar")
    public String guardarEvaluacion(@Valid @ModelAttribute("evaluacion") Evaluacion evaluacion,
                                    BindingResult bindingResult,
                                    @RequestParam(name = "estudianteId", required = false) Long estudianteId,
                                    @RequestParam(name = "cursoId", required = false) Long cursoId,
                                    Model model,
                                    RedirectAttributes redirectAttributes) {
        // Aqui recuperamos el estudiante y el curso seleccionados en el formulario.
        Estudiante estudianteSeleccionado = null;
        Curso cursoSeleccionado = null;

        if (estudianteId != null) {
            estudianteSeleccionado = estudianteService.obtenerPorId(estudianteId);
            evaluacion.setEstudiante(estudianteSeleccionado);
        } else {
            bindingResult.rejectValue("estudiante", "required", "Debes seleccionar un estudiante");
        }
        if (cursoId != null) {
            cursoSeleccionado = cursoService.obtenerPorId(cursoId);
            evaluacion.setCurso(cursoSeleccionado);
        } else {
            bindingResult.rejectValue("curso", "required", "Debes seleccionar un curso");
        }

        if (estudianteSeleccionado != null && cursoSeleccionado != null) {
            Long cursoSeleccionadoId = cursoSeleccionado.getId();

            // Esta validacion evita guardar una evaluacion en un curso no asignado al estudiante.
            boolean cursoAsignado = estudianteSeleccionado.getCursos().stream()
                    .anyMatch(curso -> curso.getId().equals(cursoSeleccionadoId));

            if (!cursoAsignado) {
                bindingResult.rejectValue("curso", "notAssigned",
                        "El estudiante seleccionado no tiene asignado ese curso");
            }
        }

        if (bindingResult.hasErrors()) {
            // Si falta algun dato o una regla no se cumple, volvemos al formulario con los errores.
            return cargarFormulario(model, evaluacion, evaluacion.getId() != null);
        }

        evaluacionService.guardar(evaluacion);
        redirectAttributes.addFlashAttribute("mensajeExito", "Evaluacion guardada correctamente");
        return "redirect:/evaluaciones";
    }

    @GetMapping("/editar/{id}")
    public String mostrarFormularioEdicion(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        try {
            return cargarFormulario(model, evaluacionService.obtenerPorId(id), true);
        } catch (NoSuchElementException ex) {
            redirectAttributes.addFlashAttribute("mensajeError", "La evaluacion no existe");
            return "redirect:/evaluaciones";
        }
    }

    @PostMapping("/eliminar/{id}")
    public String eliminarEvaluacion(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        evaluacionService.eliminarPorId(id);
        redirectAttributes.addFlashAttribute("mensajeExito", "Evaluacion eliminada correctamente");
        return "redirect:/evaluaciones";
    }

    private String cargarFormulario(Model model, Evaluacion evaluacion, boolean modoEdicion) {
        // Este metodo evita repetir el mismo bloque de codigo cada vez que abrimos el formulario.
        model.addAttribute("evaluacion", evaluacion);
        model.addAttribute("modoEdicion", modoEdicion);
        cargarCatalogos(model);
        return "evaluaciones-form";
    }

    private void cargarCatalogos(Model model) {
        // Cargamos las listas para los select del formulario.
        model.addAttribute("estudiantesDisponibles", estudianteService.listarTodos());
        model.addAttribute("cursosDisponibles", cursoService.listarTodos());
    }
}
