/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package plataforma.de.streaming;

import java.util.ArrayList;

/**
 *
 * @author thiag
 */
public class Plataforma {
    private String nombre;
    private ArrayList<Usuario> usuario;
    private ArrayList<Suscripcion> suscripcion;
    private ArrayList<Serie> serie;
    
    public Plataforma(String nombre) {
        this.nombre = nombre;
        
    }
    
    public void aggUsuario(Usuario usuario){
        this.usuario.add(usuario);
    }
    public void aggSuscripcion(String nombre, String beneficios, float precio){
        Suscripcion suscripcion = new Suscripcion (nombre, beneficios, precio);
        this.suscripcion.add(suscripcion);
    }
    
    public void aggSerie(Serie serie){
        this.serie.add(serie);
    }
    
    
    
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    
}
