/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package plataforma.de.streaming;

import java.util.ArrayList;

/**
 *
 * @author thiag
 * 
 * 
 */
public class Serie {
    private String nombre;
    private String descipcion;
    private ArrayList<Temporada> temporada;
    
   
    public Serie(String nombre, String descipcion) {
        this.nombre = nombre;
        this.descipcion = descipcion;
    }
    
    public void aggTemporada(int numeroTemporada){
        Temporada temporada = new Temporada(numeroTemporada);
        this.temporada.add(temporada);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescipcion() {
        return descipcion;
    }

    public void setDescipcion(String descipcion) {
        this.descipcion = descipcion;
    }
    
    
}
