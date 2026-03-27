package com.springedumanager.controller;

import com.springedumanager.entity.Curso;
import com.springedumanager.service.CursoService;
import com.springedumanager.service.EstudianteService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.NoSuchElementException;

@Controller
@RequestMapping("/cursos")
public class CursoController {

    // Este controlador maneja el modulo de cursos.
    private final CursoService cursoService;
    private final EstudianteService estudianteService;

    public CursoController(CursoService cursoService, EstudianteService estudianteService) {
        this.cursoService = cursoService;
        this.estudianteService = estudianteService;
    }

    @GetMapping
    public String listarCursos(Model model) {
        // Enviamos la lista completa de cursos a la vista.
        model.addAttribute("cursos", cursoService.listarTodos());
        return "cursos-lista";
    }

    @GetMapping("/detalle/{id}")
    public String verDetalleCurso(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        try {
            // Mostramos el curso y los estudiantes que estan inscritos en el.
            Curso curso = cursoService.obtenerPorId(id);
            model.addAttribute("curso", curso);
            model.addAttribute("estudiantes", estudianteService.buscarPorCurso(id));
            return "cursos-detalle";
        } catch (NoSuchElementException ex) {
            redirectAttributes.addFlashAttribute("mensajeError", "El curso no existe");
            return "redirect:/cursos";
        }
    }

    @GetMapping("/nuevo")
    public String mostrarFormulario(Model model) {
        return cargarFormulario(model, new Curso(), false);
    }

    @PostMapping("/guardar")
    public String guardarCurso(@Valid @ModelAttribute("curso") Curso curso,
                               BindingResult bindingResult,
                               @ModelAttribute(name = "modoEdicion") boolean modoEdicion,
                               Model model,
                               RedirectAttributes redirectAttributes) {
        // Si falta un dato o una validacion falla, volvemos al formulario.
        if (bindingResult.hasErrors()) {
            return cargarFormulario(model, curso, modoEdicion);
        }

        // Cuando es un curso nuevo, revisamos que el id no se repita.
        if (!modoEdicion && cursoService.idDuplicado(curso.getId())) {
            bindingResult.rejectValue("id", "duplicate", "Ya existe un curso con ese id");
            return cargarFormulario(model, curso, false);
        }

        // Tambien revisamos que el nombre del curso no este repetido.
        if (cursoService.nombreDuplicado(curso)) {
            bindingResult.rejectValue("nombre", "duplicate", "Ya existe un curso con ese nombre");
            return cargarFormulario(model, curso, modoEdicion);
        }

        cursoService.guardar(curso);
        redirectAttributes.addFlashAttribute("mensajeExito", "Curso guardado correctamente");
        return "redirect:/cursos";
    }

    @GetMapping("/editar/{id}")
    public String mostrarFormularioEdicion(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        try {
            return cargarFormulario(model, cursoService.obtenerPorId(id), true);
        } catch (NoSuchElementException ex) {
            redirectAttributes.addFlashAttribute("mensajeError", "El curso no existe");
            return "redirect:/cursos";
        }
    }

    @PostMapping("/eliminar/{id}")
    public String eliminarCurso(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        cursoService.eliminarPorId(id);
        redirectAttributes.addFlashAttribute("mensajeExito", "Curso eliminado correctamente");
        return "redirect:/cursos";
    }

    private String cargarFormulario(Model model, Curso curso, boolean modoEdicion) {
        // Este metodo centraliza la carga del formulario para no repetir codigo.
        model.addAttribute("curso", curso);
        model.addAttribute("modoEdicion", modoEdicion);
        return "cursos-form";
    }
}
