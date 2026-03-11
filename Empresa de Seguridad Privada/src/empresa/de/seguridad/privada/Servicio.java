/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package empresa.de.seguridad.privada;

import java.time.LocalDate;
import java.util.ArrayList;

/**
 *
 * @author thiag
 */
public class Servicio {
    private LocalDate fechaInicio;
    private String duracion;
    private ArrayList<Turno> turno;
    private ArrayList<Guardia> guardia;
    
    
    

    public Servicio(LocalDate fechaInicio, String duracion, String compañiaContratante) {
        this.fechaInicio = fechaInicio;
        this.duracion = duracion;
        
    }
    
    public void aggGuardia(Guardia guardia){
        this.guardia.add(guardia);
    }
    
    public void aggTurno(String horaInicio,String horaFin){
        Turno turno = new Turno(horaInicio, horaFin);
        this.turno.add(turno);
        
    }
    public LocalDate getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(LocalDate fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public String getDuracion() {
        return duracion;
    }

    public void setDuracion(String duracion) {
        this.duracion = duracion;
    }

    
}
