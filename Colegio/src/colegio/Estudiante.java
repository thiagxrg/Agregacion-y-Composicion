/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package colegio;

import java.time.LocalDate;
import java.util.ArrayList;

/**
 *
 * @author thiag
 */
public class Estudiante {
    private String tipoEvaluacion;
    private LocalDate fecha;
    private String porcentaje;
    private ArrayList<Curso> curso;
    
    public Estudiante(String tipoEvaluacion, LocalDate fecha, String porcentaje) {
        this.tipoEvaluacion = tipoEvaluacion;
        this.fecha = fecha;
        this.porcentaje = porcentaje;
    }
    
    public void aggCurso(Curso curso){
        this.curso.add(curso);
    }

    public String getTipoEvaluacion() {
        return tipoEvaluacion;
    }

    public void setTipoEvaluacion(String tipoEvaluacion) {
        this.tipoEvaluacion = tipoEvaluacion;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public String getPorcentaje() {
        return porcentaje;
    }

    public void setPorcentaje(String porcentaje) {
        this.porcentaje = porcentaje;
    }
    
    
}




