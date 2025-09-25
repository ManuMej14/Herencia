package org.uniquindio.edu.co.poo.model;

import java.util.ArrayList;

public class Profesor {
    private String identificacion;
    private String nombre;
    private String tituloAcademico;
    private String aniosExperiencia;
    private ArrayList<Materia> listaMaterias;

    public Profesor(String identificacion, String nombre, String tituloAcademico, String aniosExperiencia, ArrayList<Materia> listaMaterias) {
        this.identificacion = identificacion;
        this.nombre = nombre;
        this.tituloAcademico = tituloAcademico;
        this.aniosExperiencia = aniosExperiencia;
        this.listaMaterias = listaMaterias;
    }

    public String getIdentificacion() {
        return identificacion;
    }

    public void setIdentificacion(String identificacion) {
        this.identificacion = identificacion;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTituloAcademico() {
        return tituloAcademico;
    }

    public void setTituloAcademico(String tituloAcademico) {
        this.tituloAcademico = tituloAcademico;
    }

    public String getAniosExperiencia() {
        return aniosExperiencia;
    }

    public void setAniosExperiencia(String aniosExperiencia) {
        this.aniosExperiencia = aniosExperiencia;
    }

    public ArrayList<Materia> getListaMaterias() {
        return listaMaterias;
    }

    public void setListaMaterias(ArrayList<Materia> listaMaterias) {
        this.listaMaterias = listaMaterias;
    }


}
