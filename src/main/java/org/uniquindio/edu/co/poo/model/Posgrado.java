package org.uniquindio.edu.co.poo.model;

import java.util.ArrayList;

public class Posgrado extends Estudiante{
    private String temaInvestigacion;
    private TipoEstudio tipoEstudio;

    public Posgrado(int identificador, String nombre, String identificacion, String programaAcademico, int semestre, ArrayList<Materia> listaMaterias, String temaInvestigacion, TipoEstudio tipoEstudio) {
        super(identificador, nombre, identificacion, programaAcademico, semestre, listaMaterias);
        this.temaInvestigacion = temaInvestigacion;
        this.tipoEstudio = tipoEstudio;
    }

    public String getTemaInvestigacion() {
        return temaInvestigacion;
    }

    public void setTemaInvestigacion(String temaInvestigacion) {
        this.temaInvestigacion = temaInvestigacion;
    }

    public TipoEstudio getTipoEstudio() {
        return tipoEstudio;
    }

    public void setTipoEstudio(TipoEstudio tipoEstudio) {
        this.tipoEstudio = tipoEstudio;
    }
}
