package com.springedumanager.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Entity
@Table(name = "evaluaciones")
public class Evaluacion {

    // Este id identifica cada resultado guardado de una evaluacion.
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // El titulo representa el nombre de la actividad o prueba.
    @NotBlank(message = "El titulo es obligatorio")
    @Column(nullable = false)
    private String titulo;

    // Guardamos la fecha en que se registro esa evaluacion.
    @NotNull(message = "La fecha es obligatoria")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Column(nullable = false)
    private LocalDate fecha;

    // La nota se valida para que quede en la escala de 1.0 a 7.0.
    @NotNull(message = "La nota es obligatoria")
    @DecimalMin(value = "1.0", message = "La nota minima es 1.0")
    @DecimalMax(value = "7.0", message = "La nota maxima es 7.0")
    @Column(nullable = false)
    private Double nota;

    // Cada evaluacion pertenece a un solo estudiante.
    @NotNull(message = "Debes seleccionar un estudiante")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "estudiante_id", nullable = false)
    private Estudiante estudiante;

    // Cada evaluacion tambien pertenece a un solo curso.
    @NotNull(message = "Debes seleccionar un curso")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "curso_id", nullable = false)
    private Curso curso;

    public Evaluacion() {
    }

    public Evaluacion(Long id, String titulo, LocalDate fecha, Double nota, Estudiante estudiante, Curso curso) {
        this.id = id;
        this.titulo = titulo;
        this.fecha = fecha;
        this.nota = nota;
        this.estudiante = estudiante;
        this.curso = curso;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public Double getNota() {
        return nota;
    }

    public void setNota(Double nota) {
        this.nota = nota;
    }

    public Estudiante getEstudiante() {
        return estudiante;
    }

    public void setEstudiante(Estudiante estudiante) {
        this.estudiante = estudiante;
    }

    public Curso getCurso() {
        return curso;
    }

    public void setCurso(Curso curso) {
        this.curso = curso;
    }
}
