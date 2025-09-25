package org.uniquindio.edu.co.poo.model;

import java.util.ArrayList;

public class Materia {

    private String codigo;
    private String nombre;
    private int horasSemana;
    private int credito;
    private int semestre;
    private ArrayList<Estudiante> listaEstudiantes;
    private ArrayList<Profesor> listaProfesores;

    public Materia(String codigo, String nombre, int horasSemana, int credito, int semestre, ArrayList<Estudiante> listaEstudiantes, ArrayList<Profesor> listaProfesores) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.horasSemana = horasSemana;
        this.credito = credito;
        this.semestre = semestre;
        this.listaEstudiantes = listaEstudiantes;
        this.listaProfesores = listaProfesores;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getHorasSemana() {
        return horasSemana;
    }

    public void setHorasSemana(int horasSemana) {
        this.horasSemana = horasSemana;
    }

    public int getCredito() {
        return credito;
    }

    public void setCredito(int credito) {
        this.credito = credito;
    }

    public int getSemestre() {
        return semestre;
    }

    public void setSemestre(int semestre) {
        this.semestre = semestre;
    }

    public ArrayList<Estudiante> getListaEstudiantes() {
        return listaEstudiantes;
    }

    public void setListaEstudiantes(ArrayList<Estudiante> listaEstudiantes) {
        this.listaEstudiantes = listaEstudiantes;
    }

    public ArrayList<Profesor> getListaProfesores() {
        return listaProfesores;
    }

    public void setListaProfesores(ArrayList<Profesor> listaProfesores) {
        this.listaProfesores = listaProfesores;
    }

    public int totalHorasSemana() {
        }
    }



}
