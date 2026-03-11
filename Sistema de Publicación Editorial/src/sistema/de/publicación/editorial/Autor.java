/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package sistema.de.publicación.editorial;

import java.time.LocalDate;
import java.util.ArrayList;

/**
 *
 * @author thiag
 */
public class Autor {
    private String nombre;
    private String correo;
    private String telefono;
    private ArrayList<Libro> libro;
    
    public Autor(String nombre, String correo, String telefono) {
        this.nombre = nombre;
        this.correo = correo;
        this.telefono = telefono;
    }
    
    public void aggLibro(String titulo, String ISBN, LocalDate fechaPublicacion){
        Libro libro = new Libro (titulo, ISBN, fechaPublicacion);
        this.libro.add(libro);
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

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
    
    
  
}
