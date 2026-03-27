package com.springedumanager.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "cursos")
public class Curso {

    // Este id se escribe manualmente y no puede superar 4 digitos.
    @Id
    @NotNull(message = "El id del curso es obligatorio")
    @Min(value = 1, message = "El id del curso debe ser mayor que 0")
    @Max(value = 9999, message = "El id del curso debe tener maximo 4 digitos")
    private Long id;

    // El nombre del curso debe ser unico para que no existan cursos duplicados.
    @NotBlank(message = "El nombre del curso es obligatorio")
    @Column(nullable = false, unique = true)
    private String nombre;

    // La descripcion permite explicar de que trata el curso.
    @NotBlank(message = "La descripcion es obligatoria")
    @Column(nullable = false)
    private String descripcion;

    public Curso() {
    }

    public Curso(Long id, String nombre, String descripcion) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
}
