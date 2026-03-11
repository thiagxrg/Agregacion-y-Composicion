/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package colegio;

import java.util.ArrayList;

/**
 *
 * @author thiag
 */
public class Docente {
    private String nombre;
    private String materia;
    private ArrayList<Curso> curso;

    public Docente(String nombre, String materia) {
        this.nombre = nombre;
        this.materia = materia;
    }
    
    public void aggCurso(Curso curso){
        this.curso.add(curso);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getMateria() {
        return materia;
    }

    public void setMateria(String materia) {
        this.materia = materia;
    }
    
    
    
}
