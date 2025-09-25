package org.uniquindio.edu.co.poo.model;

import java.util.ArrayList;

public class Estudiante {
    private int identificador;
    private String nombre;
    private String identificacion;
    private String programaAcademico;
    private int semestre;
    private ArrayList<Materia> listaMaterias;

    public Estudiante(int identificador, String nombre, String identificacion, String programaAcademico, int semestre, ArrayList<Materia> listaMaterias) {
        this.identificador = identificador;
        this.nombre = nombre;
        this.identificacion = identificacion;
        this.programaAcademico = programaAcademico;
        this.semestre = semestre;
        this.listaMaterias = listaMaterias;
    }

    public int getIdentificador() {
        return identificador;
    }

    public void setIdentificador(int identificador) {
        this.identificador = identificador;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getIdentificacion() {
        return identificacion;
    }

    public void setIdentificacion(String identificacion) {
        this.identificacion = identificacion;
    }

    public String getProgramaAcademico() {
        return programaAcademico;
    }

    public void setProgramaAcademico(String programaAcademico) {
        this.programaAcademico = programaAcademico;
    }

    public int getSemestre() {
        return semestre;
    }

    public void setSemestre(int semestre) {
        this.semestre = semestre;
    }

    public ArrayList<Materia> getListaMaterias() {
        return listaMaterias;
    }

    public void setListaMaterias(ArrayList<Materia> listaMaterias) {
        this.listaMaterias = listaMaterias;
    }
}
