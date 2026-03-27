package com.springedumanager.dto;

// Esta clase no se guarda en la base de datos.
// Solo se usa para mostrar un resumen de una evaluacion agrupada en la pantalla.
public class EvaluacionResumen {

    private final Long idReferencia;
    private final String titulo;
    private final String curso;
    private final int cantidadAlumnos;

    // Guardamos el id de una fila real solo para tener una referencia que permita abrir el detalle.
    public EvaluacionResumen(Long idReferencia, String titulo, String curso, int cantidadAlumnos) {
        this.idReferencia = idReferencia;
        this.titulo = titulo;
        this.curso = curso;
        this.cantidadAlumnos = cantidadAlumnos;
    }

    public Long getIdReferencia() {
        return idReferencia;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getCurso() {
        return curso;
    }

    public int getCantidadAlumnos() {
        return cantidadAlumnos;
    }
}
