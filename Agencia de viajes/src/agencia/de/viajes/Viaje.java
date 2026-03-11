/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package agencia.de.viajes;

import java.time.LocalDate;
import java.util.ArrayList;

/**
 *
 * @author thiag
 */
public class Viaje {
    private String destino;
    private LocalDate fecha;
    private float costo;
    private ArrayList<ReservaHotel> reservahotel;
    private ArrayList<Actividades> actividades;

    public Viaje(String destino, LocalDate fecha, float costo) {
        this.destino = destino;
        this.fecha = fecha;
        this.costo = costo;
    }
    
    public void aggReservahotel(String nombre, float costo){
        ReservaHotel reservaHotel = new ReservaHotel(nombre, costo);
        this.reservahotel.add(reservaHotel);
    }
    
    public void aggActividades (String nombre){
        Actividades actividades = new Actividades(nombre);
        this.actividades.add(actividades);
    }
    

    public String getDestino() {
        return destino;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public float getCosto() {
        return costo;
    }

    public void setCosto(float costo) {
        this.costo = costo;
    }
    
    
    
}
