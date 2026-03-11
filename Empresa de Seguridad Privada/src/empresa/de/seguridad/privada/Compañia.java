/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package empresa.de.seguridad.privada;

import java.util.ArrayList;

/**
 *
 * @author thiag
 */
public class Compañia {
    private String name;
    private String direccion;
    private ArrayList<Servicio> servicio;
    private ArrayList<Guardia> guardia;
    
    
    public Compañia(String name, String direccion) {
        this.name = name;
        this.direccion = direccion;
    }
    
    public void aggServicio(Servicio servicio){
        this.servicio.add(servicio);
        
    }
    public void aggGuardia(Guardia guardia){
        this.guardia.add(guardia);
    }
    
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }
    
    
}
