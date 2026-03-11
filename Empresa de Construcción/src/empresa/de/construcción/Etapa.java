/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package empresa.de.construcción;

import java.util.ArrayList;

/**
 *
 * @author thiag
 */
public class Etapa {
    private String tipoEtapa;
    private ArrayList<Actividad> actividad;
    
    
    public Etapa(String tipoEtapa) {
        this.tipoEtapa = tipoEtapa;
    }
    
    public void aggActividad(String descripcion, String duracion){
        Actividad actividad = new Actividad (descripcion, duracion);
        this.actividad.add(actividad);
    }
    
    public String getTipoEtapa() {
        return tipoEtapa;
    }

    public void setTipoEtapa(String tipoEtapa) {
        this.tipoEtapa = tipoEtapa;
    }
    
    
}
