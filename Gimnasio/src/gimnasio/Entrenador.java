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
public class Entrenador {
    private String nombre;
    private String correo;
    private ArrayList<Cliente> cliente;
    
 
    public Entrenador(String nombre, String correo) {
        this.nombre = nombre;
        this.correo = correo;
    }
    
    public void aggCliente(Cliente cliente){
        this.cliente.add(cliente);  
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }
    
    
}
