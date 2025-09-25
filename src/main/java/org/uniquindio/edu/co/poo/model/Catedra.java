package org.uniquindio.edu.co.poo.model;

import java.util.ArrayList;

public class Catedra extends Profesor{
    private int horasContratadas;
    private String empresaExterna;

    public Catedra(String identificacion, String nombre, String tituloAcademico, String aniosExperiencia, ArrayList<Materia> listaMaterias, int horasContratadas, String empresaExterna) {
        super(identificacion, nombre, tituloAcademico, aniosExperiencia, listaMaterias);
        this.horasContratadas = horasContratadas;
        this.empresaExterna = empresaExterna;
    }

    public int getHorasContratadas() {
        return horasContratadas;
    }

    public void setHorasContratadas(int horasContratadas) {
        this.horasContratadas = horasContratadas;
    }

    public String getEmpresaExterna() {
        return empresaExterna;
    }

    public void setEmpresaExterna(String empresaExterna) {
        this.empresaExterna = empresaExterna;
    }
}
