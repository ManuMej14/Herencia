package org.uniquindio.edu.co.poo.model;

import java.util.ArrayList;

public class Planta extends Profesor{
    private String proyectoInvestigacion;
    private DedicacionTiempo dedicacionTiempo;

    public Planta(String identificacion, String nombre, String tituloAcademico, String aniosExperiencia, ArrayList<Materia> listaMaterias, String proyectoInvestigacion, DedicacionTiempo dedicacionTiempo) {
        super(identificacion, nombre, tituloAcademico, aniosExperiencia, listaMaterias);
        this.proyectoInvestigacion = proyectoInvestigacion;
        this.dedicacionTiempo = dedicacionTiempo;
    }

    public String getProyectoInvestigacion() {
        return proyectoInvestigacion;
    }

    public void setProyectoInvestigacion(String proyectoInvestigacion) {
        this.proyectoInvestigacion = proyectoInvestigacion;
    }

    public DedicacionTiempo getDedicacionTiempo() {
        return dedicacionTiempo;
    }

    public void setDedicacionTiempo(DedicacionTiempo dedicacionTiempo) {
        this.dedicacionTiempo = dedicacionTiempo;
    }
}
