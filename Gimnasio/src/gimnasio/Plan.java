/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gimnasio;

import java.util.ArrayList;

/**
 *
 * @author thiag
 */
public class Plan {
    private String nombre;
    private float costo;
    private String beneficios;
    private ArrayList<Rutinas> rutinas;
    
    public Plan(String nombre, float costo, String beneficios) {
        this.nombre = nombre;
        this.costo = costo;
        this.beneficios = beneficios;
    }
    
    public void aggRutinas(String ejercicio, int series){
        Rutinas rutinas = new Rutinas(ejercicio, series);
        this.rutinas.add(rutinas);
    }
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public float getCosto() {
        return costo;
    }

    public void setCosto(float costo) {
        this.costo = costo;
    }

    public String getBeneficios() {
        return beneficios;
    }

    public void setBeneficios(String beneficios) {
        this.beneficios = beneficios;
    }
    
    
}
