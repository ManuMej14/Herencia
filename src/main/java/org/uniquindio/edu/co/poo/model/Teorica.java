package org.uniquindio.edu.co.poo.model;

import java.util.ArrayList;

public class Teorica extends Materia{
    public Teorica(String codigo, String nombre, int horasSemana, int credito, int semestre, ArrayList<Estudiante> listaEstudiantes, ArrayList<Profesor> listaProfesores) {
        super(codigo, nombre, horasSemana, credito, semestre, listaEstudiantes, listaProfesores);
    }
}
