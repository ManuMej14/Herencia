package org.uniquindio.edu.co.poo.model;

import java.util.ArrayList;

public class Pregrado extends Estudiante {
    private String beca;
    private int promedioAcumulado;

    public Pregrado(int identificador, String nombre, String identificacion, String programaAcademico, int semestre, ArrayList<Materia> listaMaterias, String beca, int promedioAcumulado) {
        super(identificador, nombre, identificacion, programaAcademico, semestre, listaMaterias);
        this.beca = beca;
        this.promedioAcumulado = promedioAcumulado;
    }

    public String getBeca() {
        return beca;
    }

    public void setBeca(String beca) {
        this.beca = beca;
    }

    public int getPromedioAcumulado() {
        return promedioAcumulado;
    }

    public void setPromedioAcumulado(int promedioAcumulado) {
        this.promedioAcumulado = promedioAcumulado;
    }
}
