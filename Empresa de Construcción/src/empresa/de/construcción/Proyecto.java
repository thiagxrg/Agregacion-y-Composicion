/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package empresa.de.construcción;

import java.util.ArrayList;

/**
 *
 * @author thiag
 */
public class Proyecto {
    private String nombre;
    private String ubicacion;
    private float presupuesto;
    private ArrayList<Ingeniero> ingeniero;
    private ArrayList<Etapa> etapa;
    

    public Proyecto(String nombre, String ubicacion, float presupuesto) {
        this.nombre = nombre;
        this.ubicacion = ubicacion;
        this.presupuesto = presupuesto;
    }
    
    public void aggIngeniero(Ingeniero ingeniero){
        this.ingeniero.add(ingeniero);
        
    }
    
    public void aggEtapa(String tipoEtapa){
        Etapa etapa = new Etapa(tipoEtapa);
        this.etapa.add(etapa);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    public float getPresupuesto() {
        return presupuesto;
    }

    public void setPresupuesto(float presupuesto) {
        this.presupuesto = presupuesto;
    }
    
}
