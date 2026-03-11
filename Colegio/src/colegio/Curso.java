/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package colegio;

import java.util.ArrayList;

/**
 *
 * @author thiag
 */
public class Curso {
    private String nombre;
    private int codigo;
    private ArrayList<Evaluacion> evaluacion;

    public Curso(String nombre, int codigo) {
        this.nombre = nombre;
        this.codigo = codigo;
    }
    
    public void aggEvaluacion(String nombre, String grado, int edad){
        Evaluacion evaluacion = new Evaluacion(nombre, grado, edad);
        this.evaluacion.add(evaluacion);
    }
    
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }
    
    
    
}
