package com.springedumanager.controller;

import com.springedumanager.entity.Estudiante;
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

import java.util.List;
import java.util.NoSuchElementException;

@Controller
@RequestMapping("/estudiantes")
public class EstudianteController {

    // Este controlador se encarga del CRUD de estudiantes.
    private final EstudianteService estudianteService;
    private final CursoService cursoService;
    private final EvaluacionService evaluacionService;

    public EstudianteController(EstudianteService estudianteService,
                                CursoService cursoService,
                                EvaluacionService evaluacionService) {
        this.estudianteService = estudianteService;
        this.cursoService = cursoService;
        this.evaluacionService = evaluacionService;
    }

    @GetMapping
    public String listarEstudiantes(Model model) {
        model.addAttribute("estudiantes", estudianteService.listarTodos());
        return "estudiantes-lista";
    }

    @GetMapping("/detalle/{id}")
    public String verDetalleEstudiante(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        try {
            // La ficha del estudiante muestra sus datos basicos, sus cursos y sus evaluaciones.
            Estudiante estudiante = estudianteService.obtenerPorId(id);
            model.addAttribute("estudiante", estudiante);
            model.addAttribute("evaluaciones", evaluacionService.buscarPorEstudiante(id));
            return "estudiantes-detalle";
        } catch (NoSuchElementException ex) {
            redirectAttributes.addFlashAttribute("mensajeError", "El estudiante no existe");
            return "redirect:/estudiantes";
        }
    }

    @GetMapping("/nuevo")
    public String mostrarFormulario(Model model) {
        return cargarFormulario(model, new Estudiante(), false);
    }

    @PostMapping("/guardar")
    public String guardarEstudiante(@Valid @ModelAttribute("estudiante") Estudiante estudiante,
                                    BindingResult bindingResult,
                                    @RequestParam(name = "cursoIds", required = false) List<Long> cursoIds,
                                    Model model,
                                    RedirectAttributes redirectAttributes) {
        // Convertimos la lista de ids elegidos en objetos Curso reales.
        estudiante.setCursos(cursoService.obtenerPorIds(cursoIds));

        if (bindingResult.hasErrors()) {
            return cargarFormulario(model, estudiante, estudiante.getId() != null);
        }

        // Antes de guardar, validamos que no se repita el rut ni el correo.
        if (estudianteService.rutDuplicado(estudiante)) {
            bindingResult.rejectValue("rut", "duplicate", "El rut ya esta registrado");
            return cargarFormulario(model, estudiante, estudiante.getId() != null);
        }

        if (estudianteService.correoDuplicado(estudiante)) {
            bindingResult.rejectValue("correo", "duplicate", "El correo ya esta registrado");
            return cargarFormulario(model, estudiante, estudiante.getId() != null);
        }

        estudianteService.guardar(estudiante);
        redirectAttributes.addFlashAttribute("mensajeExito", "Estudiante guardado correctamente");
        return "redirect:/estudiantes";
    }

    @GetMapping("/editar/{id}")
    public String mostrarFormularioEdicion(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        try {
            return cargarFormulario(model, estudianteService.obtenerPorId(id), true);
        } catch (NoSuchElementException ex) {
            redirectAttributes.addFlashAttribute("mensajeError", "El estudiante no existe");
            return "redirect:/estudiantes";
        }
    }

    @PostMapping("/eliminar/{id}")
    public String eliminarEstudiante(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        estudianteService.eliminarPorId(id);
        redirectAttributes.addFlashAttribute("mensajeExito", "Estudiante eliminado correctamente");
        return "redirect:/estudiantes";
    }

    private String cargarFormulario(Model model, Estudiante estudiante, boolean modoEdicion) {
        // Este metodo prepara todo lo necesario para abrir el formulario.
        model.addAttribute("estudiante", estudiante);
        model.addAttribute("modoEdicion", modoEdicion);
        model.addAttribute("cursosDisponibles", cursoService.listarTodos());
        return "estudiantes-form";
    }
}
