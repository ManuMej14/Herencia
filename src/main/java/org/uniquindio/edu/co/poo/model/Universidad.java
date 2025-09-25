package org.uniquindio.edu.co.poo.model;

import java.util.ArrayList;

public record Universidad(String nombre, String nit, String direccion, ArrayList<Estudiante> listaEstudiantes, ArrayList<Profesor> listaProfesores, ArrayList<Materia> listaMaterias) {
}
