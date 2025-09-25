package org.uniquindio.edu.co.poo.model;

import java.util.ArrayList;

public class Practica extends Materia{
    private int horasPracticaSemana;
    private int laboratorios;

    public Practica(String codigo, String nombre, int horasSemana, int credito, int semestre, ArrayList<Estudiante> listaEstudiantes, ArrayList<Profesor> listaProfesores, int horasPracticaSemana, int laboratorios) {
        super(codigo, nombre, horasSemana, credito, semestre, listaEstudiantes, listaProfesores);
        this.horasPracticaSemana = horasPracticaSemana;
        this.laboratorios = laboratorios;
    }

    public int getHorasPracticaSemana() {
        return horasPracticaSemana;
    }

    public void setHorasPracticaSemana(int horasPracticaSemana) {
        this.horasPracticaSemana = horasPracticaSemana;
    }

    public int getLaboratorios() {
        return laboratorios;
    }

    public void setLaboratorios(int laboratorios) {
        this.laboratorios = laboratorios;
    }
}
